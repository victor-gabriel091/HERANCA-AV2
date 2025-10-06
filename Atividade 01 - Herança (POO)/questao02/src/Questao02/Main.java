package Questao02;

public class Main {
    public static void main(String[] args) {
        Veiculo[] lista = new Veiculo[3];

        lista[0] = new Carro("Volkswagen", "Gol", 2);
        lista[1] = new Moto("Honda", "CG 160", 160);
        lista[2] = new Carro("Fiat", "Uno", 4);

        for (Veiculo v : lista) {
            v.exibirInfo();
        }
    }
}
