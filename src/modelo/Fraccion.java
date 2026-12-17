package modelo;

/**
 *
 * @author experto
 */
public class Fraccion {
    //ARTRIBUTOS
    public int numerador;
    public int denominador;
    public String tipoFraccion;
    
    //METODOS

    @Override
    public String toString() {
        return numerador + "/" + denominador;
    }
    
}
