package matrice;

public class Matrice {

    static void affiche(int[][] t) {

        for (int i = 0; i < t.length; i++) {

            for (int j = 0; j < t[i].length; j++) {
                System.out.print(t[i][j] + "\t");
            }

            System.out.println();
        }
    }

    public static void main(String[] args)
            throws InterruptedException {

        int n = Integer.parseInt(
                args.length > 0 ? args[0] : "10"
        );

        if (n <= 0) {
            System.out.println("Erreur : n doit être positif.");
            return;
        }

        int[][] m = new int[n][n];

        int[] som = new int[n];

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                m[i][j] = (int) (Math.random() * 10);
            }
        }

        System.out.println("===== MATRICE =====");
        affiche(m);

        // 6. Créer le tableau des threads
        ThreadSom[] threadSoms = new ThreadSom[n];

        System.out.println("\n===== DEMARRAGE DES THREADS =====");

        for (int i = 0; i < n; i++) {

            threadSoms[i] = new ThreadSom(m[i], i);

            threadSoms[i].start();
        }

        for (int i = 0; i < n; i++) {

            threadSoms[i].join();
        }

        System.out.println("\n===== SOMMES DES LIGNES =====");

        int total = 0;

        for (int i = 0; i < n; i++) {

            som[i] = threadSoms[i].getSom();

            System.out.println("Ligne " + i + " -> " + som[i]);

            total += som[i];
        }

        System.out.println("\n===== RESULTAT FINAL =====");

        System.out.println("Somme = " + total);
    }
}
