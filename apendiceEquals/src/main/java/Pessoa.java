import java.util.Objects;

public final class Pessoa {

    private final String nome;
    private final Integer idade;
    private final String documento; // Ex: CPF

    public Pessoa(String nome, Integer idade, String documento) {
        this.nome = nome;
        this.idade = idade;
        this.documento = documento;
    }

    public String getNome() {
        return nome;
    }

    public Integer getIdade() {
        return idade;
    }

    public String getDocumento() {
        return documento;
    }

    @Override
    public boolean equals(Object o) {

        // 1. Verifica se é exatamente o mesmo objeto na memória
        if (this == o) return true;

        // 2. Se o objeto comparado é null ou de outra classe, já é falso
        if (o == null || getClass() != o.getClass()) return false;

        // 3. Converte o Object para Pessoa
        Pessoa pessoa = (Pessoa) o;

        // 4. Compara os atributos relevantes
        return Objects.equals(nome, pessoa.nome)
                && Objects.equals(idade, pessoa.idade)
                && Objects.equals(documento, pessoa.documento);
    }

    @Override
    public int hashCode() {
        // Gera um hash consistente com os campos usados no equals
        return Objects.hash(nome, idade, documento);
    }

    @Override
    public String toString() {
        return "Pessoa {" +
                "nome='" + nome + '\'' +
                ", idade=" + idade +
                ", documento='" + documento + '\'' +
                '}';
    }
}
