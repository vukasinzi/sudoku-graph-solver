import java.util.HashSet;

public class Cvor {
    private int id;
    private int red;
    private int kolona;
    private HashSet<Cvor> susedi;
    private HashSet<Integer> domen;



    private int vrednost;

    public Cvor(int n,int i, int j,int vrednost){
        id = i*n+j;
        red = i;
        kolona = j;
        susedi = new HashSet<Cvor>();
        this.vrednost = vrednost;
    }
    public int getVrednost() {
        return vrednost;
    }

    public void setVrednost(int vrednost) {
        this.vrednost = vrednost;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getRed() {
        return red;
    }

    public void setRed(int red) {
        this.red = red;
    }

    public int getKolona() {
        return kolona;
    }

    public void setKolona(int kolona) {
        this.kolona = kolona;
    }

    public HashSet<Cvor> getSusedi() {
        return susedi;
    }

    public void setSusedi(HashSet<Cvor> susedi) {
        this.susedi = susedi;
    }
    public void inicijalniDomen(int n){

            domen = new HashSet<>();
            if(vrednost == 0)
            {
                for(int broj = 1; broj <= n; broj++){
                    domen.add(broj);
                }
            }
            else
                    domen.add(vrednost);



    }
    public HashSet<Integer> getDomen() {
        return domen;
    }

    public void setDomen(HashSet<Integer> domen) {
        this.domen = domen;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cvor cvor = (Cvor) o;
        return id == cvor.id;
    }

    @Override
    public int hashCode() {
        return id;
    }

    public void generisiSusede(){

    }

}
