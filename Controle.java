package Cadastro;

public class Controle {
    public static void main(String[] args) {
        Cliente<Integer, String> cliente1 = new Cliente<>("Marina", "Albano", 19, "Rua Felipe Baicha, 85", "marinaaalbano6@gmail.com");
        cliente1.imprimir();
    }
}
