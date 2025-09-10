import java.util.*;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.summarizingDouble;

public class Main {
    public static void main(String[] args) {
        Empregado[] empregado = {
                new Empregado("Antonio", "RH", 10000.00,10),
                new Empregado("Maria", "TI", 25000.00,9),
                new Empregado("Daniela", "Comunicação", 35000.00,5),
                new Empregado("Pedro", "Financeiro", 15000.00,3),
        };
        // gera uma lista a partir do vetor
        List<Empregado> listaEmpregado = Arrays.asList(empregado);

        var listaNova = listaEmpregado.stream()
                .filter(e -> e.getNome().startsWith("A"))
                .map(e -> e.getNome().toUpperCase())
                .toList();
//        List<String> nomes = Arrays.asList("Antonio", "Maria", "Daniela", "Pedro");
//
//        var listaNova = nomes.stream()
//                .filter(n -> n.startsWith("A"))     // filtra nomes com A
//                .map(String::toUpperCase)           // transforma em maiúsculo
//                .toList();
//
//        System.out.println(listaNova);

//        var salarioNovo = listaEmpregado.stream()
//                .map(e -> {
//                    double novoSalario;
//                    if (e.getAnosExperiencia() >= 5) {
//                        novoSalario = e.getSalario() * 1.20; // 20%
//                    } else {
//                        novoSalario = e.getSalario() * 1.10; // 10%
//                    }
//                    return new Empregado(e.getNome(), e.getDepartamento(), novoSalario, e.getAnosExperiencia());
//                })
//                .toList();

        var salarioNovo2 = listaEmpregado.stream()
                .map(e -> new Empregado(
                        e.getNome(),
                        e.getDepartamento(),
                        e.getSalario() * (e.getAnosExperiencia() >= 5 ? 1.20 : 1.10),
                        e.getAnosExperiencia()
                ))
                .toList();

        Produto[]  produtos = {
                new Produto("Celular", 5000, "Eletrônicos"),
                new Produto("PS5", 5000, "Eletrônicos"),
                new Produto("Caderno", 5000, "Papelaria"),
                new Produto("Caneta", 5000, "Papelaria"),
                new Produto("Ruffles", 5000, "Comidas")
        };

        List<Produto> listaProduto = Arrays.asList(produtos);

        listaProduto.stream()
                .filter(p -> p.getCategoria().equalsIgnoreCase("Eletrônicos")
                && p.getPreco()>1000)
//                .map(p -> "%s - Preço com desconto: %.2f"
//                        .formatted(p.getNome().toUpperCase(), p.getPreco() * 0.9))
                .map(p -> p.getNome().toUpperCase() +
                        " - Preço com desconto: " +
                        p.getPreco()*0.9
                )
                .forEach(System.out::println);

//        String resultadoCompleto = listaProduto.stream()
//                .filter(p -> p.getCategoria().equalsIgnoreCase("Eletrônicos") && p.getPreco() > 1000)
//                .reduce("",
//                        (acc, p) -> acc + p.getNome().toUpperCase() +
//                                " - Preço com desconto: " + (p.getPreco() * 0.9) + "\n",
//                        String::concat
//                );
//
//        System.out.print(resultadoCompleto);

        List<ProdutoCompleto> produtosCompletos = Arrays.asList(
                new ProdutoCompleto("Notebook", 3000.0, "Eletrônicos", 4.5, true),
                new ProdutoCompleto("TV", 2500.0, "Eletrônicos", 4.2, true),
                new ProdutoCompleto("Camiseta", 80.0, "Vestuário", 4.1, true),
                new ProdutoCompleto("Sapato", 200.0, "Vestuário", 3.8, true),
                new ProdutoCompleto("Geladeira", 4000.0, "Eletrodomésticos", 4.7, true),
                new ProdutoCompleto("Batedeira", 600.0, "Eletrodomésticos", 4.0, false)
        );

//        // a) Filtrar apenas produtos em estoque e com avaliação >= 4.0
//        var filtrados = produtosCompletos.stream()
//                .filter(p -> p.isEmEstoque() && p.getAvaliacao() >= 4.0)
//                .map(p -> Map.entry(
//                        p.getNome().toUpperCase(),
//                        p.getPreco() * (1 - (p.getCategoria().equalsIgnoreCase("Eletrônicos") ? 0.15 : 0.10))
//                ))
//                .collect(groupingBy(
//                        entry -> produtosCompletos.stream()
//                                .filter(p -> p.getNome().equalsIgnoreCase(entry.getKey()))
//                                .findFirst().get().getCategoria()
//                ));
//
//        var filtrados2 = produtosCompletos.stream()
//                .filter(p -> p.isEmEstoque() && p.getAvaliacao() >= 4.0)
//                .map(p -> new Object[]{
//                        p.getNome().toUpperCase(),
//                        p.getPreco() * (1 - (p.getCategoria().equalsIgnoreCase("Eletrônicos") ? 0.15 : 0.10)),
//                        p.getCategoria()
//                })
//                .toList();
//
//        var agrupados = filtrados2.stream()
//                .collect(groupingBy(
//                        arr -> (String) arr[2] // categoria
//                ));
//
//        agrupados.forEach((categoria, lista) -> {
//            System.out.println("\nCategoria: " + categoria);
//            System.out.println("Quantidade: " + lista.size());
//
//            DoubleSummaryStatistics stats = lista.stream()
//                    .collect(summarizingDouble(arr -> (double) arr[1]));
//            System.out.println("Soma: " + stats.getSum());
//            System.out.println("Média: " + stats.getAverage());
//            System.out.println("Mín: " + stats.getMin());
//            System.out.println("Máx: " + stats.getMax());
//
//            System.out.println("Produtos ordenados por preço final (desc):");
//            lista.stream()
//                    .sorted(Comparator.comparingDouble(arr -> (double) arr[1]).reversed())
//                    .forEach(arr -> System.out.println(" - " + arr[0] + " | " + arr[1]));
//        });
//
//        // d) Top 3 geral
//        System.out.println("\nTop 3 produtos (todas categorias) por preço final:");
//        filtrados2.stream()
//                .sorted(Comparator.comparingDouble(arr -> (double) arr[1]).reversed())
//                .limit(3)
//                .forEach(arr -> System.out.println(arr[0] + " | " + arr[1] + " | " + arr[2]));
//

        // a) e b) - filtrar e já calcular precoFinal
//        var filtrados = produtosCompletos.stream()
//                .filter(p -> p.isEmEstoque() && p.getAvaliacao() >= 4.0)
//                .map(p -> Map.of(
//                        "nome", p.getNome().toUpperCase(),
//                        "categoria", p.getCategoria(),
//                        "precoFinal", p.getPreco() * (1 - (p.getCategoria().equalsIgnoreCase("Eletrônicos") ? 0.15 : 0.10))
//                ))
//                .toList();
//
//        // c) Agrupar por categoria
//        var agrupados = filtrados.stream()
//                .collect(groupingBy(p -> (String) p.get("categoria")));
//
//        agrupados.forEach((categoria, lista) -> {
//            System.out.println("\nCategoria: " + categoria);
//            System.out.println("Quantidade: " + lista.size());
//
//            DoubleSummaryStatistics stats = lista.stream()
//                    .collect(summarizingDouble(p -> (double) p.get("precoFinal")));
//            System.out.println("Soma: " + stats.getSum());
//            System.out.println("Média: " + stats.getAverage());
//            System.out.println("Mín: " + stats.getMin());
//            System.out.println("Máx: " + stats.getMax());
//
//            System.out.println("Produtos ordenados por preço final (desc):");
//            lista.stream()
//                    .sorted(Comparator.comparingDouble(p -> (double) p.get("precoFinal")).reversed())
//                    .forEach(p -> System.out.println(" - " + p.get("nome") + " | " + p.get("precoFinal")));
//        });
//
//        // d) Top 3 geral
//        System.out.println("\nTop 3 produtos (todas categorias) por preço final:");
//        filtrados.stream()
//                .sorted(Comparator.comparingDouble(p -> (double) p.get("precoFinal")).reversed())
//                .limit(3)
//                .forEach(p -> System.out.println(p.get("nome") + " | " + p.get("precoFinal") + " | " + p.get("categoria")));
//    }

//        List<ProdutoProcessado> produtosProcessados = produtosCompletos.stream()
//                // a) Filtrar produtos em estoque com avaliação >= 4.0
//                .filter(p -> p.isEmEstoque() && p.getAvaliacao() >= 4.0)
//                // b) Mapear para novo objeto com nome em maiúsculo e preço com desconto
//                .map(p -> new ProdutoProcessado(
//                        p.getNome().toUpperCase(),
//                        calcularPrecoComDesconto(p.getPreco(), p.getCategoria()),
//                        p.getCategoria()
//                ))
//                .collect(Collectors.toList());
//
//        // c) Agrupar por categoria e calcular estatísticas
//        Map<String, List<ProdutoProcessado>> produtosPorCategoria = produtosProcessados.stream()
//                .collect(Collectors.groupingBy(ProdutoProcessado::getCategoria));
//
//        produtosPorCategoria.forEach((categoria, lista) -> {
//            DoubleSummaryStatistics stats = lista.stream()
//                    .mapToDouble(ProdutoProcessado::getPrecoFinal)
//                    .summaryStatistics();
//
//            List<String> nomesOrdenados = lista.stream()
//                    .sorted((p1, p2) -> Double.compare(p2.getPrecoFinal(), p1.getPrecoFinal()))
//                    .map(ProdutoProcessado::getNomeUpper)
//                    .collect(Collectors.toList());
//
//            System.out.println("CATEGORIA: " + categoria);
//            System.out.println("  Quantidade: " + stats.getCount());
//            System.out.println("  Soma: R$ " + String.format("%.2f", stats.getSum()));
//            System.out.println("  Média: R$ " + String.format("%.2f", stats.getAverage()));
//            System.out.println("  Mínimo: R$ " + String.format("%.2f", stats.getMin()));
//            System.out.println("  Máximo: R$ " + String.format("%.2f", stats.getMax()));
//            System.out.println("  Nomes ordenados por preço: " + nomesOrdenados);
//            System.out.println();
//        });
//
//        // d) Top 3 produtos por preço final (decrescente)
//        System.out.println("TOP 3 PRODUTOS POR PREÇO FINAL:");
//        produtosProcessados.stream()
//                .sorted((p1, p2) -> Double.compare(p2.getPrecoFinal(), p1.getPrecoFinal()))
//                .limit(3)
//                .forEach(p -> System.out.println(String.format("  %s - R$ %.2f (%s)",
//                        p.getNomeUpper(), p.getPrecoFinal(), p.getCategoria())));
//    }

        List<ProdutoProcessado> produtosProcessados = produtosCompletos.stream()
                // a) Filtrar produtos em estoque com avaliação >= 4.0
                .filter(p -> p.isEmEstoque() && p.getAvaliacao() >= 4.0)
                // b) Mapear para novo objeto com nome em maiúsculo e preço com desconto
                .map(p -> new ProdutoProcessado(
                        p.getNome().toUpperCase(),
                        calcularPrecoComDesconto(p.getPreco(), p.getCategoria()),
                        p.getCategoria()
                ))
                .toList();

        // c) Agrupar por categoria e calcular estatísticas
        Map<String, List<ProdutoProcessado>> produtosPorCategoria = produtosProcessados.stream()
                .collect(Collectors.groupingBy(ProdutoProcessado::getCategoria));

        produtosPorCategoria.forEach((categoria, lista) -> {
            DoubleSummaryStatistics stats = lista.stream()
                    .mapToDouble(ProdutoProcessado::getPrecoFinal)
                    .summaryStatistics();

            List<String> nomesOrdenados = lista.stream()
                    .sorted((p1, p2) -> Double.compare(p2.getPrecoFinal(), p1.getPrecoFinal()))
                    .map(ProdutoProcessado::getNomeUpper)
                    .collect(Collectors.toList());

            System.out.println("CATEGORIA: " + categoria);
            System.out.println("  Quantidade: " + stats.getCount());
            System.out.println("  Soma: R$ " + String.format("%.2f", stats.getSum()));
            System.out.println("  Média: R$ " + String.format("%.2f", stats.getAverage()));
            System.out.println("  Mínimo: R$ " + String.format("%.2f", stats.getMin()));
            System.out.println("  Máximo: R$ " + String.format("%.2f", stats.getMax()));
            System.out.println("  Nomes ordenados por preço: " + nomesOrdenados);
            System.out.println();
        });

        // d) Top 3 produtos por preço final usando reduce
        System.out.println("TOP 3 PRODUTOS POR PREÇO FINAL:");
        String top3 = produtosProcessados.stream()
                .sorted((p1, p2) -> Double.compare(p2.getPrecoFinal(), p1.getPrecoFinal()))
                .limit(3)
                .map(p -> String.format("  %s - R$ %.2f (%s)",
                        p.getNomeUpper(), p.getPrecoFinal(), p.getCategoria()))
                .reduce("", (acc, linha) -> acc + linha + "\n");

        System.out.print(top3);
    }

    // Método utilitário para calcular preço com desconto
    private static double calcularPrecoComDesconto(double preco, String categoria) {
        double desconto = categoria.equals("Eletrônicos") ? 0.15 : 0.10;
        return preco * (1 - desconto);
    }
}
