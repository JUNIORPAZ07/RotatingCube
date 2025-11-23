public class RotatingCube {

    static final int WIDTH = 120;
    static final int HEIGHT = 40;
    static final double DIST = 3;
    static final double SCALE = 20;

    public static void main(String[] args) throws Exception {

        double angleX = 0;
        double angleY = 0;
        double angleZ = 0;

        while (true) {
            char[][] screen = new char[HEIGHT][WIDTH];
            for (int i = 0; i < HEIGHT; i++)
                for (int j = 0; j < WIDTH; j++)
                    screen[i][j] = ' ';

            double[][] cubePoints = {
                    {-1, -1, -1}, {1, -1, -1}, {1, 1, -1}, {-1, 1, -1},
                    {-1, -1, 1}, {1, -1, 1}, {1, 1, 1}, {-1, 1, 1}
            };

            int[][] edges = {
                    {0,1},{1,2},{2,3},{3,0},
                    {4,5},{5,6},{6,7},{7,4},
                    {0,4},{1,5},{2,6},{3,7}
            };

            for (int[] edge : edges) {
                double[] p1 = rotate(cubePoints[edge[0]], angleX, angleY, angleZ);
                double[] p2 = rotate(cubePoints[edge[1]], angleX, angleY, angleZ);

                projectAndDraw(screen, p1, p2);
            }

            // Clear
            System.out.print("\u001b[H\u001b[2J");

            // Print
            for (int i = 0; i < HEIGHT; i++) {
                System.out.println(new String(screen[i]));
            }

            angleX += 0.04;
            angleY += 0.03;
            angleZ += 0.02;

            Thread.sleep(20);  // ~50 FPS
        }
    }

    static double[] rotate(double[] p, double ax, double ay, double az) {
        double x = p[0], y = p[1], z = p[2];

        double sinX = Math.sin(ax), cosX = Math.cos(ax);
        double sinY = Math.sin(ay), cosY = Math.cos(ay);
        double sinZ = Math.sin(az), cosZ = Math.cos(az);

        double y1 = y * cosX - z * sinX;
        double z1 = y * sinX + z * cosX;
        y = y1; z = z1;

        double x2 = x * cosY + z * sinY;
        double z2 = -x * sinY + z * cosY;
        x = x2; z = z2;

        double x3 = x * cosZ - y * sinZ;
        double y3 = x * sinZ + y * cosZ;

        return new double[]{x3, y3, z};
    }

    static void projectAndDraw(char[][] s, double[] p1, double[] p2) {
        int x1 = (int)(WIDTH/2 + (p1[0] / (p1[2] + DIST)) * SCALE);
        int y1 = (int)(HEIGHT/2 - (p1[1] / (p1[2] + DIST)) * SCALE);
        int x2 = (int)(WIDTH/2 + (p2[0] / (p2[2] + DIST)) * SCALE);
        int y2 = (int)(HEIGHT/2 - (p2[1] / (p2[2] + DIST)) * SCALE);

        drawLine(s, x1, y1, x2, y2);
    }

    static void drawLine(char[][] s, int x1, int y1, int x2, int y2) {
        int dx = Math.abs(x2 - x1), dy = Math.abs(y2 - y1);
        int sx = x1 < x2 ? 1 : -1, sy = y1 < y2 ? 1 : -1;
        int err = dx - dy;

        while (true) {
            if (y1 >= 0 && y1 < HEIGHT && x1 >= 0 && x1 < WIDTH)
                s[y1][x1] = 'O';

            if (x1 == x2 && y1 == y2) break;

            int e2 = 2 * err;
            if (e2 > -dy) { err -= dy; x1 += sx; }
            if (e2 < dx) { err += dx; y1 += sy; }
        }
    }
}
