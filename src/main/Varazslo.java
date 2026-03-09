
package main;


public class Varazslo {

    private int ero;
    private int mana;
    private boolean jo;
    
    public Varazslo(int ero, int mana){
        this.ero = ero > 0 ? ero : 1;
        this.mana = mana > 0 ? mana : 1;
        setJo(jo);
    }
    
    public String allapot(){
        String allapot = "Varázsló (erõ: "+ero+", mana: "+mana+", jó: "+jo+")";
        return allapot;
    }
    
    public int varazsol(){
        mana--;
        return mana;
    }
    
    public String cselekszik(){
    String cselekedet;
    if(jo){
        cselekedet = "épít";
    } else {
        cselekedet = "rombol";
    }
    return cselekedet;
    }
    
    public int getEro(){
        return ero;
    }
    
    public int getMana(){
        return mana;
    }
    
    public boolean getJo(){
        return jo;
    }
    
    public void setJo(boolean jo){
        this.jo = jo;
    }
    
    public boolean egyformaEro(Varazslo masik){
        return this.ero == masik.ero;
    }
    
    public boolean egyformaMana(Varazslo masik){
        return this.mana == masik.mana;
    }
    
    public boolean egyformaJo(Varazslo masik){
        return this.jo == masik.jo;
    }
}
