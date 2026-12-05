
public class Main {
    public static void realizarTransferencia(double saldo, double valor) {
        try {
            if (valor > saldo) {
                throw new ArithmeticException("Saldo insuficiente para transferência!");
            }

            if (valor <= 0) {
                throw new IllegalArgumentException("Valor inválido!");
            }

            System.out.println("Transferência realizada com sucesso!");

        } catch (ArithmeticException | IllegalArgumentException e) {

            throw new RuntimeException(
                    "Não foi possível realizar a transferência.", e
            );
        }
    }

    public static void main(String[] args) {
        double saldo = 500.00;
        double valor = 800.00;

        try {
            realizarTransferencia(saldo, valor);

        } catch (RuntimeException e) {

            System.out.println("Erro: " + e.getMessage());

            System.out.println("Causa original: " +
                    e.getCause().getMessage());

            System.out.println("Tipo do erro original: " +
                    e.getCause().getClass().getSimpleName());
        }
    }
}
