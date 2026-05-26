import java.util.HashSet;
import java.util.Objects;

class Pessoa {
    private String nome;
    private int idade;

    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    // Define quando dois objetos são considerados iguais
    @Override
    public boolean equals(Object obj) {

        // Verifica se é o mesmo objeto na memória
        if (this == obj) {
            return true;
        }

        // Verifica se o objeto é nulo ou de classe diferente
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        // Faz o casting para Pessoa
        Pessoa pessoa = (Pessoa) obj;

        // Compara nome e idade
        return idade == pessoa.idade &&
                Objects.equals(nome, pessoa.nome);
    }

    // hash baseado nos atributos
    @Override
    public int hashCode() {
        return Objects.hash(nome, idade);
    }

    @Override
    public String toString() {
        return "Pessoa{" +
                "nome='" + nome + '\'' +
                ", idade=" + idade +
                '}';
    }
}

public class CadastroPessoa {

    public static void main(String[] args) {

        HashSet<Pessoa> pessoas = new HashSet<>();

        pessoas.add(new Pessoa("João", 20));
        pessoas.add(new Pessoa("Maria", 25));
        pessoas.add(new Pessoa("João", 20)); // repetido
        pessoas.add(new Pessoa("Carlos", 30));
        pessoas.add(new Pessoa("Maria", 25)); // repetido
        pessoas.add(new Pessoa("Ana", 18));


        System.out.println("Quantidade de pessoas no conjunto: " + pessoas.size());

        System.out.println("\nPessoas cadastradas:");

        for (Pessoa p : pessoas) {
            System.out.println(p);
        }

        // Explicação
        System.out.println("\nEXPLICAÇÃO:");
        System.out.println("O HashSet não permite elementos duplicados.");
        System.out.println("Como os métodos equals() e hashCode() foram sobrescritos,");
        System.out.println("duas pessoas com mesmo nome e idade são consideradas iguais.");
        System.out.println("Por isso, os objetos repetidos não foram adicionados ao conjunto.");
    }
}