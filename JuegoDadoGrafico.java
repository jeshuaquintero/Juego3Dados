
/**
 * Write a description of class JuegoDadoGrafico here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
/**
 * Clase que combina la lógica de JuegoDado con la visualización en DadoGrafico.
 */
/**
 * Clase que combina la lógica de JuegoDado con la visualización en DadoGrafico.
 * 
 * @author Jeshua Quintero
 * @version 1
 */
public class JuegoDadoGrafico {
    private JuegoDado juego;          // Lógica de los 3 dados
    private DadoGrafico dadoG1;       // Gráficos de cada dado
    private DadoGrafico dadoG2;
    private DadoGrafico dadoG3;

    // Constructor: inicializa la lógica y los gráficos
    public JuegoDadoGrafico() {
        juego = new JuegoDado();

        // Colocamos los dados separados en el lienzo
        dadoG1 = new DadoGrafico(50, 50);
        dadoG2 = new DadoGrafico(200, 50);
        dadoG3 = new DadoGrafico(350, 50);
    }

    /**
     * Lanza los tres dados y actualiza la parte gráfica.
     */
    public void jugar() {
        //Lógica: lanzar los 3 dados
        juego.lanzar3Dados();

        //Obtener las caras de cada dado
        int cara1 = juego.getDado1().getCaraActual();
        int cara2 = juego.getDado2().getCaraActual();
        int cara3 = juego.getDado3().getCaraActual();

        //Dibujar los dados en pantalla
        dadoG1.dibujarCara(cara1);
        dadoG2.dibujarCara(cara2);
        dadoG3.dibujarCara(cara3);

        //Mostrar resultados en consola
        System.out.println("Dado 1: " + cara1);
        System.out.println("Dado 2: " + cara2);
        System.out.println("Dado 3: " + cara3);
        System.out.println("La suma es: " + juego.suma3Dados());

        String resultado = juego.ganador() ? "🎉 Felicidades, Ganaste!" : "Lo siento, Perdiste";
        System.out.println(resultado);
    }
}

