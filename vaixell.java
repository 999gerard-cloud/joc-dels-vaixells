import java.util.Scanner;

public class vaixell {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== JOC DELS VAIXELLS ===");
        System.out.println("Encerta les coordenades (A-D i 1-4)!");git add vaixell.java
        char[][] taulell = new char[4][4];
        char[] lletres = {'A', 'B', 'C', 'D'};

        // Omplim el taulell inicial amb '*'
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                taulell[i][j] = '*';
            }
        }

        // Posició aleatòria del vaixell (0 a 3)
        int filaVaixell = (int) (Math.random() * 4);
        int columneVaixell = (int) (Math.random() * 4);

        boolean enfonsat = false;

        // Bucle principal de la partida fins a enfonsar el vaixell
        while (!enfonsat) {
            System.out.println("  1 2 3 4");
            for (int i = 0; i < 4; i++) {
                System.out.print(lletres[i] + " ");
                for (int j = 0; j < 4; j++) {
                    System.out.print(taulell[i][j] + " ");
                }
                System.out.println();
            }

            String coord = "";
            boolean valida = false;

            // Validació del format de la coordenada
            while (!valida) {
                System.out.print("Escriu una coordenada (A-D i 1-4): ");
                coord = sc.next().toUpperCase();

                if (coord.length() == 2
                        && coord.charAt(0) >= 'A' && coord.charAt(0) <= 'D'
                        && coord.charAt(1) >= '1' && coord.charAt(1) <= '4') {
                    valida = true;
                } else {
                    System.out.println("Coordenada no valida! Torna-ho a provar.");
                }
            }

            // Convertim la coordenada a índexs (0-3)
            int fila = coord.charAt(0) - 'A';
            int col = coord.charAt(1) - '1';

            // Comprovem si ha encertat o ha fet aigua
            if (fila == filaVaixell && col == columneVaixell) {
                taulell[fila][col] = 'X';
                System.out.println("Has encertat i enfonsat el vaixell!");
                enfonsat = true;
            } else {
                taulell[fila][col] = 'O';
                System.out.println("Aigua! Torna-ho a provar.");
            }
        }

        // Mostrem el taulell final amb la 'X'
        System.out.println("  1 2 3 4");
        for (int i = 0; i < 4; i++) {
            System.out.print(lletres[i] + " ");
            for (int j = 0; j < 4; j++) {
                System.out.print(taulell[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}



    