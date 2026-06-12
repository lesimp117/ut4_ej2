public class Piramide {

    private double ladoBase;
    private double altura;

    public Piramide(double ladoBase, double altura) {
        this.ladoBase = ladoBase;
        this.altura = altura;
    }

    public double getLadoBase() {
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