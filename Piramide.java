public class Piramide {/*aqui es donde hacemos todos los calculos de la piramide*/

    private double ladoBase;
    private double altura;

    public Piramide(double ladoBase, double altura) { /*aqui se determina los valores que introduce el usuario para usarlos aqui */
        this.ladoBase = ladoBase;
        this.altura = altura;
    }

    public double getLadoBase() {/*aqui se hacen todos los calculos necesarios*/
        return ladoBase;
    }

    public double getAltura() {
        return altura;
    }

    public void setLadoBase(double ladoBase) {
        this.ladoBase = ladoBase;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }


    public double calcularAreaBase() {
        return ladoBase * ladoBase;
    }


    public float calcularVolumen() {
        return (float) ((calcularAreaBase() * altura) / 3);
    }
}