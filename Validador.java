public class Validador {

    public boolean validarEmail(String email) {
        // Expressão regular simples para validar formato de e-mail
        String padraoEmail = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        return email != null && email.matches(padraoEmail);
    }

    public static void main(String[] args) {
        Validador validador = new Validador();

        // Testes
        String email1 = "usuario@exemplo.com";
        String email2 = "email_invalido@";

        System.out.println(email1 + " -> " + validador.validarEmail(email1)); // true
        System.out.println(email2 + " -> " + validador.validarEmail(email2)); // false
    }
}
