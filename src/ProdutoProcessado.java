public class ProdutoProcessado {
    private String nomeUpper;
    private double precoFinal;
    private String categoria;

    public ProdutoProcessado(String nomeUpper, double precoFinal, String categoria) {
        this.nomeUpper = nomeUpper;
        this.precoFinal = precoFinal;
        this.categoria = categoria;
    }

    public String getNomeUpper() { return nomeUpper; }
    public double getPrecoFinal() { return precoFinal; }
    public String getCategoria() { return categoria; }
}
