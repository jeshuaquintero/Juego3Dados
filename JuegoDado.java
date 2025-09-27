
/**
 * Write a description of class JuegoDado here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class JuegoDado
{
    private Dado d1;
    private Dado d2;
    private Dado d3;
    
    public JuegoDado(){
        d1=new Dado();
        d2=new Dado();
        d3=new Dado();
    }
    
    public void lanzar3Dados(){
        d1.lanzar();
        d2.lanzar();
        d3.lanzar();
    }
    
    public boolean sonLos3Iguales(){
        if(d1.getCaraActual()==d2.getCaraActual()&&d1.getCaraActual()==d3.getCaraActual()){
            return true;
        }else{
            return false;
        }
    }
    
    public int suma3Dados(){
        return d1.getCaraActual()+d2.getCaraActual()+d3.getCaraActual();
    }
    
    public boolean ganador(){
        if(suma3Dados()>14 || sonLos3Iguales()){
            return true;
        }else{
            return false;
        }
    }
    
    public void jugar(){
        lanzar3Dados();
        System.out.println(d1);
        System.out.println(d2);
        System.out.println(d3);
        System.out.println("La Suma es: "+suma3Dados());
        String resultado = ganador()?"Felicidades Ganaste":"Lo sieno, Perdiste";
        System.out.println(resultado);
        
    }
    public Dado getDado1(){ 
        return d1; 
    }
    public Dado getDado2(){ 
        return d2; 
    }
    public Dado getDado3(){ 
        return d3; 
    }
}