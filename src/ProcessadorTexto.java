public abstract class ProcessadorTexto {

    public String converterTexto(String entrada) {
        char[] caracteres = extrairCaracteres(entrada);
        char[] caracteresConvertidos = converterCaracteres(caracteres);
        return juntarCaracteres(caracteresConvertidos);
    }

    protected char[] extrairCaracteres(String texto) {
        return texto.toCharArray();
    }

    protected abstract char[] converterCaracteres(char[] chars);

    protected String juntarCaracteres(char[] chars) {
        return new String(chars);
    }
}
