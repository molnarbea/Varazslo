
package main;


public class Varazslo {

    private final int ero;
    private final int mana;
    private boolean jo;
    
    public Varazslo(int ero, int mana){
        this.ero = ero > 0 ? ero : 1;
        this.mana = mana > 0 ? mana : 1;
        setJo(jo);
    }
    
    public int varazsol(){
        return mana*(ero*2);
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
}
