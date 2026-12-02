package com.mycompany.fundamentosprogramacion_jeesie;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.Scanner;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class ModuloGeometrico {

    // Limite permitido para las coordenadas
    private static final double LIMITE_COORDENADA = 1000000;

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        ejecutarModuloGeometrico(read);
        read.close();
    }

    // ==========================================
    // MODULO GEOMETRICO-VECTORIAL
    // ==========================================

    public static void ejecutarModuloGeometrico(Scanner read) {

        String punto1;
        String punto2;

        String[] separacion1;
        String[] separacion2;

        double x1 = 0;
        double y1 = 0;
        double x2 = 0;
        double y2 = 0;

        boolean datosValidos = false;

        // Repetir mientras las coordenadas sean incorrectas
        while (!datosValidos) {

            System.out.println("\n===== MODULO GEOMETRICO-VECTORIAL =====");

            System.out.print("Ingresa el punto 1 (x,y): ");
            punto1 = read.nextLine();

            System.out.print("Ingresa el punto 2 (x,y): ");
            punto2 = read.nextLine();

            // Separar las coordenadas utilizando la coma
            separacion1 = punto1.split(",", -1);
            separacion2 = punto2.split(",", -1);

            // Verificar que cada punto tenga exactamente dos coordenadas
            if (separacion1.length != 2 || separacion2.length != 2) {

                System.out.println("Error: cada punto debe tener exactamente dos coordenadas.");
                System.out.println("Ejemplo: 5,8");
                continue;
            }

            try {

                // Convertir las cadenas a numeros decimales
                x1 = Double.parseDouble(separacion1[0].trim());
                y1 = Double.parseDouble(separacion1[1].trim());

                x2 = Double.parseDouble(separacion2[0].trim());
                y2 = Double.parseDouble(separacion2[1].trim());

                // Comprobar que no sean NaN ni infinito
                if (!Double.isFinite(x1) || !Double.isFinite(y1)
                        || !Double.isFinite(x2) || !Double.isFinite(y2)) {

                    System.out.println("Error: las coordenadas deben ser numeros finitos.");
                    continue;
                }

                // Comprobar que las coordenadas esten dentro del limite
                if (Math.abs(x1) > LIMITE_COORDENADA
                        || Math.abs(y1) > LIMITE_COORDENADA
                        || Math.abs(x2) > LIMITE_COORDENADA
                        || Math.abs(y2) > LIMITE_COORDENADA) {

                    System.out.println("Error: las coordenadas no pueden superar +/- 1000000.");
                    continue;
                }

                // Si llegamos aqui, los datos son validos
                datosValidos = true;

            } catch (NumberFormatException e) {

                System.out.println("Error: debes ingresar solamente numeros.");
                System.out.println("Ejemplo: -3.5, 4.2");
            }
        }

        // Calcular las diferencias entre coordenadas
        double deltaX = x2 - x1;
        double deltaY = y2 - y1;

        // Calcular la distancia entre los dos puntos
        double distancia = Math.hypot(deltaX, deltaY);

        System.out.println("\n===== RESULTADOS GEOMETRICOS =====");

        System.out.println("Punto 1: (" + x1 + ", " + y1 + ")");
        System.out.println("Punto 2: (" + x2 + ", " + y2 + ")");

        System.out.println("Delta X: " + deltaX);
        System.out.println("Delta Y: " + deltaY);

        System.out.printf("Distancia entre puntos: %.4f%n", distancia);

        // Identificar casos especiales sin impedir el calculo
        if (x1 == x2 && y1 == y2) {

            System.out.println("Nota: los puntos son identicos y la distancia es cero.");

        } else if (x1 == x2) {

            System.out.println("Nota: los puntos forman una linea vertical.");
        }

        // Mostrar la grafica en una ventana independiente
        mostrarGrafica(x1, y1, x2, y2);
    }

    // ==========================================
    // VENTANA DE LA GRAFICA
    // ==========================================

    public static void mostrarGrafica(double x1, double y1,
            double x2, double y2) {

        // Crear la ventana grafica en el hilo de Swing
        SwingUtilities.invokeLater(() -> {

            JFrame ventana = new JFrame("Grafica de los dos puntos");

            // Crear el panel donde se dibujara la grafica
            JPanel panel = new JPanel() {

                @Override
                protected void paintComponent(Graphics g) {

                    super.paintComponent(g);

                    Graphics2D g2 = (Graphics2D) g.create();

                    // Activar suavizado de lineas
                    g2.setRenderingHint(
                            RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON
                    );

                    int ancho = getWidth();
                    int alto = getHeight();

                    // Centro del plano cartesiano
                    int centroX = ancho / 2;
                    int centroY = alto / 2;

                    // Encontrar la coordenada de mayor valor absoluto
                    double maxValor = Math.max(
                            Math.max(Math.abs(x1), Math.abs(y1)),
                            Math.max(Math.abs(x2), Math.abs(y2))
                    );

                    // Evitar division entre cero
                    if (maxValor == 0) {
                        maxValor = 1;
                    }

                    // Calcular la escala para que los puntos sean visibles
                    double escala = (Math.min(ancho, alto) / 2.0 - 50)
                            / maxValor;

                    // Dibujar los ejes
                    g2.setColor(Color.BLACK);
                    g2.drawLine(0, centroY, ancho, centroY);
                    g2.drawLine(centroX, 0, centroX, alto);

                    // Convertir las coordenadas a posiciones de pantalla
                    int px1 = centroX + (int) Math.round(x1 * escala);
                    int py1 = centroY - (int) Math.round(y1 * escala);

                    int px2 = centroX + (int) Math.round(x2 * escala);
                    int py2 = centroY - (int) Math.round(y2 * escala);

                    // Dibujar el segmento que une los puntos
                    g2.setColor(Color.BLUE);
                    g2.setStroke(new BasicStroke(2));
                    g2.drawLine(px1, py1, px2, py2);

                    // Dibujar el primer punto
                    g2.setColor(Color.RED);
                    g2.fillOval(px1 - 6, py1 - 6, 12, 12);

                    // Dibujar el segundo punto
                    g2.fillOval(px2 - 6, py2 - 6, 12, 12);

                    // Mostrar las coordenadas de cada punto
                    g2.setColor(Color.BLACK);

                    g2.drawString(
                            "P1 (" + x1 + ", " + y1 + ")",
                            px1 + 8,
                            py1 - 8
                    );

                    g2.drawString(
                            "P2 (" + x2 + ", " + y2 + ")",
                            px2 + 8,
                            py2 - 8
                    );

                    g2.dispose();
                }
            };

            panel.setPreferredSize(new Dimension(600, 600));

            ventana.add(panel);

            // Cerrar solamente la ventana de la grafica
            ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            ventana.pack();
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}