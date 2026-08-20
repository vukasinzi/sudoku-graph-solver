import java.util.HashSet;

public class Matrica {

    private Cvor[] cvors;
    private int n;

    public Matrica(int[][] pocetneVrednosti,int n){
        this.n = n;
        inicijalizacijaCvorova(pocetneVrednosti,n);
        odrediSusede();
        odrediDomen();

    }
    public void ispisiMatricu() {
        for (int i = 0; i < n * n; i++) {
            System.out.print(cvors[i].getVrednost() + " ");
            if ((i + 1) % n == 0) {
                System.out.println();
            }
        }
    }
    public void odrediSusede(){
        int sqrtN = (int) Math.sqrt(n);

        for(int i = 0; i < n*n; i++){
            int red = cvors[i].getRed();
            int kolona = cvors[i].getKolona();
            int pocetni = red*n;

            for(int j = pocetni; j < pocetni+n; j++){
                if (i != j)
                    cvors[i].getSusedi().add(cvors[j]);
                if (i != kolona + n * (j - pocetni))
                    cvors[i].getSusedi().add(cvors[kolona+n*(j-pocetni)]);
            }

            int blokRed = (red / sqrtN) * sqrtN;
            int blokKolona = (kolona / sqrtN) * sqrtN;

            for(int r = blokRed; r < blokRed+sqrtN; r++){
                for(int c = blokKolona; c < blokKolona+sqrtN; c++){
                    int indeks = r*n + c;
                    if(indeks != i)
                        cvors[i].getSusedi().add(cvors[indeks]);
                }
            }
        }


    }
    public void inicijalizacijaCvorova(int[][] pocetneVrednosti,int n){
        cvors = new Cvor[n*n];
        for(int i = 0; i<n*n;i++){//inicijalizacija niza cvorova.
            int red = i/n;
            int kolona = i%n;
            cvors[i] = new Cvor(n,red,kolona,pocetneVrednosti[red][kolona]);//i/n red i%n kolona
        }

    }
    public void vratiDomen(int id, int ponistenaVrednost) {
        for (Cvor sused : cvors[id].getSusedi()) {
            if (sused.getVrednost() == 0) {
                boolean blokiran = false;

                for (Cvor susedovSused : sused.getSusedi()) {
                    if (susedovSused.getVrednost() == ponistenaVrednost) {
                        blokiran = true;
                        break;
                    }
                }

                if (!blokiran) {
                    sused.getDomen().add(ponistenaVrednost);
                }
            }
        }
    }
    public void odrediDomen(){
        for(int i=0;i<n*n;i++){
            cvors[i].inicijalniDomen(n);;
            for(Cvor c : cvors[i].getSusedi()){
                cvors[i].getDomen().remove(c.getVrednost());
            }
        }
    }
    public void odrediDomen(int id,int vrednost){
        for(Cvor c : cvors[id].getSusedi()){
            c.getDomen().remove(vrednost);
        }
    }
    public Cvor nadjiCvorMRV(){
        Cvor najbolji = null;
        int minVelicina = Integer.MAX_VALUE;

        for (int i = 0; i < n * n; i++) {
            Cvor trenutni = cvors[i];
            if (trenutni.getVrednost() == 0) {
                int velicinaDomena = trenutni.getDomen().size();
                if (velicinaDomena < minVelicina) {
                    minVelicina = velicinaDomena;
                    najbolji = trenutni;
                }
            }
        }
        return najbolji;
    }

    public boolean resi(){
        Cvor trenutni = nadjiCvorMRV();
        if (trenutni == null) {
            return true;
        }//base case
        HashSet<Integer> trenutniDomen = new HashSet<>(trenutni.getDomen());//da se izbegne exc
        for(int vrednost : trenutniDomen){
            trenutni.setVrednost(vrednost);
            odrediDomen(trenutni.getId(),vrednost);
            if(resi())
                return true;
            //backtracking
            trenutni.setVrednost(0);
            vratiDomen(trenutni.getId(),vrednost);
        }
        return false;
    }
}


