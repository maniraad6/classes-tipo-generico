package Cadastro;
public class Cliente<T, K> {
     private String nome;
    private String sobrenome;
    private T idade;
    private K endereco;
    private String email;

    public Cliente(String nome, String sobrenome, T idade, K endereco, String email) {
    this.nome = nome;
    this.sobrenome = sobrenome;
    this.idade = idade;
    this.endereco = endereco;
    this.email = email;
}

 public void imprimir() {
        System.out.println("Nome: " + nome);
        System.out.println("Sobrenome: " + sobrenome);
        System.out.println("Idade: " + idade);
        System.out.println("Endereço: " + endereco);
        System.out.println("Email: " + email);
    }
}
