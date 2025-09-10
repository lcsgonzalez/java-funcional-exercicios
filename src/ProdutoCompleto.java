public class ProdutoCompleto {
    private String nome;
    private double preco;
    private String categoria;
    private double avaliacao; // 0 a 5
    private boolean emEstoque;

    public ProdutoCompleto(String nome, double preco, String categoria, double avaliacao, boolean emEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.categoria = categoria;
        this.avaliacao = avaliacao;
        this.emEstoque = emEstoque;
    }

    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public String getCategoria() { return categoria; }
    public double getAvaliacao() { return avaliacao; }
    public boolean isEmEstoque() { return emEstoque; }
}
