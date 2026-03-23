package model;

public class Passarinho {

    private String nome;
    private String especie;
    private int idade;

    public Passarinho(String nome, String especie, int idade) {
        this.nome = nome;
        this.especie = especie;
        this.idade = idade;
    }

    public Passarinho() {
        this.nome = "Piu-Piu";
        this.especie = "Canário";
        this.idade = 1;
    }

    public void cantar() {
        System.out.println(nome + " está cantando!");
    }

    public String getNome() {
        return nome;
    }

    public String getEspecie() {
        return especie;
    }

    public int getIdade() {
        return idade;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    @Override
    public String toString() {
        return "Passarinho [nome=" + nome + ", especie=" + especie + ", idade=" + idade + "]";
    }
}