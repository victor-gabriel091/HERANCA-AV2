package Questao01;

public class TestFornecedor {
    public static void main(String[] args) {
        Fornecedor f = new Fornecedor("ACME Ltda", "Rua A, 123", "9999-9999", 10000.0, 2500.50);

        System.out.println(f);
        System.out.println("Saldo: " + f.obterSaldo());
    }
}
