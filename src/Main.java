public class Main {
    public static void main(String[] args) {
        int n = 36;
        int[][] tabla = new int[n][n];
        tabla[0][0] = 1;
        tabla[10][10] = 10;
        tabla[20][20] = 20;
        tabla[35][35] = 36;
        Matrica matrica = new Matrica(tabla, n);
        long pocetak = System.currentTimeMillis();
        if (matrica.resi()) {
            long kraj = System.currentTimeMillis();
            matrica.ispisiMatricu();
            System.out.println("Rešeno za " + (kraj - pocetak) + " ms.");
        } else {
            System.out.println("Nema rešenja.");
        }
    }
}