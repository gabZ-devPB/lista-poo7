public class Main {
    public static void main(String[] args) {

        try {
            int idade = 200;

            if (idade < 0 || idade > 150) {
                throw new IdadeInvalidaException("Idade inválida!");
            }

            System.out.println("Idade: " + idade);

        } catch (IdadeInvalidaException e) {
            System.out.println(e.getMessage());
        }
    }
}
