package util;

public class Validacoes {

    private Validacoes() {
        
    }

    public static boolean nomeValido(String nome) {
        return !(nome == null || nome.trim().isEmpty() || nome.matches(".*\\d+.*"));
    }

    public static String mensagemErroNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            return "Erro: O nome não pode estar vazio!";
        } else if (nome.matches(".*\\d+.*")) {
            return "Erro: O nome não pode conter números!";
        }
        return "";
    }

    public static boolean idadeValida(int idade) {
        return idade >= 0 && idade <= 150;
    }

    public static String mensagemErroIdade(int idade) {
        if (idade < 0) {
            return "Erro: A idade não pode ser negativa!";
        } else if (idade > 150) {
            return "Erro: Idade inválida!";
        }
        return "";
    }

    public static boolean alturaValida(double altura) {
        return altura >= 0.3 && altura <= 3.0;
    }

    public static String mensagemErroAltura(double altura) {
        if (altura < 0.3) {
            return "Erro: Altura muito baixa!";
        } else if (altura > 3.0) {
            return "Erro: Altura inválida!";
        }
        return "";
    }
}