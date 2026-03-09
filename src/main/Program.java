package main;

public class Program {
    public static void main(String[] args) {
        Program prg = new Program();
        prg.program();
    }
    public void program(){
        Varazslo v1 = new Varazslo(5,9);
        Varazslo v2 = new Varazslo(4,9);
        
        v1.setJo(true);
        v2.setJo(false);
        
        allapotKiir(v1, v2);
        
        egyforma((v1.egyformaEro(v2)), "Egyforma az erejük");
        egyforma((v1.egyformaMana(v2)), "Egyforma a manájuk");
        egyforma((v1.egyformaJo(v2)), "Egyformán jók");
        
        System.out.println("A varázsló új manája: "+v1.varazsol());
        v2.setJo(true);
        
        egyforma((v1.egyformaEro(v2)), "Egyforma az erejük");
        egyforma((v1.egyformaMana(v2)), "Egyforma a manájuk");
        egyforma((v1.egyformaJo(v2)), "Egyformán jók");
    }

    public void allapotKiir(Varazslo v1, Varazslo v2) {
        System.out.println(v1.allapot());
        System.out.println(v2.allapot());
    }
    public static void egyforma(boolean ertek, String uzenet) {
        if(ertek){
            System.out.println(uzenet);
        }
        
        
    }
    
}
