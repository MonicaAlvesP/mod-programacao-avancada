package rh;

public class Main {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario("Ana Silva", 5000);
        Funcionario gerente = new Gerente("Carlos Souza", 8000);

        System.out.println("Bônus de " + funcionario.nome + ": R$ " + funcionario.calcularBonus());
        System.out.println("Bônus de " + gerente.nome + ": R$ " + gerente.calcularBonus());
    }
}
