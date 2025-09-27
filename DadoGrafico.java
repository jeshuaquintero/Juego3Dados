
/**
 * Write a description of class DadoGrafico here.
 * 
 * @author (Jeshua Quintero) 
 * @version (1)
 */
public class DadoGrafico {
    Square cuadrado;
    Circle c1, c2, c3, c4, c5, c6;

    // Constructor por defecto
    public DadoGrafico() {
        Canvas canvas = Canvas.getCanvas();
        canvas.setVisible(true);
        cuadrado = new Square(100, 20, 20, "red", true);
    }

    // Constructor con posición
    public DadoGrafico(int x, int y) {
        Canvas canvas = Canvas.getCanvas();
        canvas.setVisible(true);
        cuadrado = new Square(100, x, y, "red", true);
    }

    // --- utilidades ---
    private void borrarCirculos() {
        if (c1 != null) c1.makeInvisible();
        if (c2 != null) c2.makeInvisible();
        if (c3 != null) c3.makeInvisible();
        if (c4 != null) c4.makeInvisible();
        if (c5 != null) c5.makeInvisible();
        if (c6 != null) c6.makeInvisible();

        c1 = c2 = c3 = c4 = c5 = c6 = null;
    }

    /** Mueve el círculo a (x,y) en coordenadas absolutas */
    private void moverA(Circle c, int x, int y) {
        int dx = x - c.getXposition();
        int dy = y - c.getYposition();
        c.moveHorizontal(dx);
        c.moveVertical(dy);
    }

    /** Crea un punto de diámetro diam en (x,y) */
    private Circle crearPunto(int x, int y, int diam) {
        Circle c = new Circle();
        c.changeSize(diam);
        moverA(c, x, y);
        c.makeVisible();
        return c;
    }

    /** Dibuja la cara del dado (1..6) sobre el cuadrado */
    public void dibujarCara(int cara) {
        borrarCirculos();

        int xPos = cuadrado.getXposition();
        int yPos = cuadrado.getYposition();
        int size = cuadrado.getSize();

        int diam = 20;           // diámetro de cada punto
        int offset = size / 4;   // separación del borde
        int center = size / 2;   // centro del dado

        // Coordenadas útiles (ya centradas por el diámetro)
        int left   = xPos + offset - diam / 2;
        int right  = xPos + size - offset - diam / 2;
        int midX   = xPos + center - diam / 2;

        int top    = yPos + offset - diam / 2;
        int bottom = yPos + size - offset - diam / 2;
        int midY   = yPos + center - diam / 2;

        switch (cara) {
            case 1:
                c1 = crearPunto(midX, midY, diam);
                break;

            case 2:
                c1 = crearPunto(left,  top,    diam);
                c2 = crearPunto(right, bottom, diam);
                break;

            case 3:
                c1 = crearPunto(left,  top,    diam);
                c2 = crearPunto(midX,  midY,   diam);
                c3 = crearPunto(right, bottom, diam);
                break;

            case 4:
                c1 = crearPunto(left,  top,    diam);
                c2 = crearPunto(right, top,    diam);
                c3 = crearPunto(left,  bottom, diam);
                c4 = crearPunto(right, bottom, diam);
                break;

            case 5:
                c1 = crearPunto(left,  top,    diam);
                c2 = crearPunto(right, top,    diam);
                c3 = crearPunto(left,  bottom, diam);
                c4 = crearPunto(right, bottom, diam);
                c5 = crearPunto(midX,  midY,   diam);
                break;

            case 6:
                // Tres a la izquierda y tres a la derecha
                c1 = crearPunto(left,  top,    diam);
                c2 = crearPunto(left,  midY,   diam);
                c3 = crearPunto(left,  bottom, diam);
                c4 = crearPunto(right, top,    diam);
                c5 = crearPunto(right, midY,   diam);
                c6 = crearPunto(right, bottom, diam);
                break;

            default:
                System.out.println("Cara inválida (use 1..6)");
        }
    }
}







    
    
    


