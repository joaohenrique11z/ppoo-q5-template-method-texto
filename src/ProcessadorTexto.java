public abstract class ProcessadorTexto {

    // Metodo Template marcado como final para impedir alteracao da ordem das etapas
    public final String converterTexto(String entrada) {
        if (entrada == null) {
            return "";
        }
        char[] caracteres = extrairCaracteres(entrada);
        char[] caracteresConvertidos = converterCaracteres(caracteres);
        return juntarCaracteres(caracteresConvertidos);
    }

    protected char[] extrairCaracteres(String texto) {
        return texto.toCharArray();
    }

    // Etapa variante implementada pelas subclasses concretas
    protected abstract char[] converterCaracteres(char[] chars);

    protected String juntarCaracteres(char[] chars) {
        return new String(chars);
    }
}
