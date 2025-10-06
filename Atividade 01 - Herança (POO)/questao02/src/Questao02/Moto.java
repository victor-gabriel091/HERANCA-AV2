package Questao02;

public class Moto extends Veiculo {
    private int cilindradas;

    public Moto(String marca, String modelo, int cilindradas) {
        super(marca, modelo);
        this.cilindradas = cilindradas;
    }

    @Override
    public void exibirInfo() {
        System.out.println("Moto - Marca: " + getMarca() + ", Modelo: " + getModelo() +
                           ", Cilindradas: " + cilindradas);
    }
}
