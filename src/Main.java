public class Main {
    public static void main(String[] args) {
        String textoOriginal = "Padroes de Projetos Orientados a Objetos - IFPE";

        ProcessadorTexto maiuscula = new TudoMaiuscula();
        ProcessadorTexto minuscula = new TudoMinuscula();

        System.out.println("Original : " + textoOriginal);
        System.out.println("Maiuscula: " + maiuscula.converterTexto(textoOriginal));
        System.out.println("Minuscula: " + minuscula.converterTexto(textoOriginal));
    }
}
