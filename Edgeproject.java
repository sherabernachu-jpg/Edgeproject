package com.mycompany.edgeproject;
       import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;


public class Edgeproject {

    public static void main(String[] args) {
        try {
            // Load image
           BufferedImage image = ImageIO.read(
    new File("C:\\Users\\hpnot\\Documents\\NetBeansProjects\\Edgeproject\\input.jpg")
);

            // Convert to grayscale
            BufferedImage gray = toGray(image);

            // Apply Sobel
            BufferedImage edges = sobel(gray);

            // Save result
           ImageIO.write(edges, "jpg",
    new File("C:\\Users\\hpnot\\Documents\\NetBeansProjects\\Edgeproject\\output.jpg")
);

            System.out.println("Done! Check output.jpg");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Convert to grayscale
    public static BufferedImage toGray(BufferedImage img) {
        int width = img.getWidth();
        int height = img.getHeight();

        BufferedImage gray = new BufferedImage(width, height, BufferedImage.TYPE_BYTE_GRAY);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int rgb = img.getRGB(x, y);

                int r = (rgb >> 16) & 0xff;
                int g = (rgb >> 8) & 0xff;
                int b = rgb & 0xff;

                int grayValue = (r + g + b) / 3;
                int newPixel = (grayValue << 16) | (grayValue << 8) | grayValue;

                gray.setRGB(x, y, newPixel);
            }
        }

        return gray;
    }

    // Sobel Edge Detection
    public static BufferedImage sobel(BufferedImage img) {
        int width = img.getWidth();
        int height = img.getHeight();

        BufferedImage edgeImg = new BufferedImage(width, height, BufferedImage.TYPE_BYTE_GRAY);

        int[][] gx = {
            {-1, 0, 1},
            {-2, 0, 2},
            {-1, 0, 1}
        };

        int[][] gy = {
            {-1, -2, -1},
            {0, 0, 0},
            {1, 2, 1}
        };

        for (int y = 1; y < height - 1; y++) {
            for (int x = 1; x < width - 1; x++) {

                int sumX = 0;
                int sumY = 0;

                for (int i = -1; i <= 1; i++) {
                    for (int j = -1; j <= 1; j++) {

                        int pixel = img.getRGB(x + j, y + i) & 0xff;

                        sumX += gx[i + 1][j + 1] * pixel;
                        sumY += gy[i + 1][j + 1] * pixel;
                    }
                }

                int magnitude = (int)Math.sqrt(sumX * sumX + sumY * sumY);

                if (magnitude > 255) magnitude = 255;

                int edgePixel = (magnitude << 16) | (magnitude << 8) | magnitude;

                edgeImg.setRGB(x, y, edgePixel);
            }
        }

        return edgeImg;
    }
}
    

