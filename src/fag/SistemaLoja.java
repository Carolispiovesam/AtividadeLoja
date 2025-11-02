package fag;

import java.util.ArrayList;
import java.util.Scanner;

public class SistemaLoja {
    private ArrayList<String> loja = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

   
    private ArrayList<Integer> estoques = new ArrayList<>();
    private ArrayList<Double> precos = new ArrayList<>();
    private ArrayList<String> nomes = new ArrayList<>(); 
    
    private int notas50 = 5;
    private int notas20 = 5;
    private int notas10 = 5;

    public void cadastrarProduto() {
        System.out.print("Digite o nome do produto: ");
        String nome = scanner.nextLine().toLowerCase();
        if (nome.isEmpty()) {
            System.out.println("O nome não pode estar em branco!");
            return;
        }

        for (String n : nomes) {
            if (n.equals(nome)) {
                System.out.println("Já existe um produto com esse nome.");
                return;
            }
        }

        System.out.print("Digite o estoque do produto: ");
        int estoque = scanner.nextInt();
        scanner.nextLine();
        if (estoque < 0) {
            System.out.println("O estoque não pode ser negativo!");
            return;
        }

        System.out.print("Digite o preço do produto: ");
        double preco = scanner.nextDouble();
        scanner.nextLine();
        if (preco <= 0) {
            System.out.println("O preço deve ser maior que zero!");
            return;
        }

        nomes.add(nome);
        estoques.add(estoque);
        precos.add(preco);

      
        loja.add("Produto: " + nome + " | Estoque: " + estoque + " | Preço: " + preco);

        System.out.println("Produto cadastrado com sucesso!");
    }

    public void listarProdutos() {
        if (loja.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }
        System.out.println("\nLista de produtos:");
        for (String item : loja) {
            System.out.println(item);
        }
    }

    public void realizarVenda() {
        if (loja.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }

        listarProdutos();
        System.out.print("\nDigite o nome do produto que deseja comprar: ");
        String nome = scanner.nextLine().toLowerCase();

        int indice = -1;
        for (int i = 0; i < nomes.size(); i++) {
            if (nomes.get(i).equals(nome)) {
                indice = i;
                break;
            }
        }

        if (indice == -1) {
            System.out.println("Produto não encontrado.");
            return;
        }

        System.out.println("Produto selecionado: " + loja.get(indice));

        System.out.print("Digite a quantidade que deseja comprar: ");
        int qtd = scanner.nextInt();
        scanner.nextLine();

        if (qtd > estoques.get(indice)) {
            System.out.println("Estoque insuficiente!");
            return;
        }

      
        double total = precos.get(indice) * qtd;
        System.out.println("Total da compra: R$ " + total);

        System.out.print("Digite o valor pago pelo cliente: ");
        double pago = scanner.nextDouble();
        scanner.nextLine();

        if (pago < total) {
            System.out.println("Valor insuficiente.");
            return;
        }

        double troco = pago - total;
        int valor = (int) troco;
        int usar50 = 0, usar20 = 0, usar10 = 0;

        while (valor >= 50 && notas50 > 0) {
            valor -= 50;
            notas50--;
            usar50++;
        }
        while (valor >= 20 && notas20 > 0) {
            valor -= 20;
            notas20--;
            usar20++;
        }
        while (valor >= 10 && notas10 > 0) {
            valor -= 10;
            notas10--;
            usar10++;
        }

        if (valor != 0) {
            System.out.println("Não há notas suficientes para o troco.");
            notas50 += usar50;
            notas20 += usar20;
            notas10 += usar10;
            return;
        }

        if (troco > 0) {
            System.out.println("Troco entregue:");
            if (usar50 > 0) System.out.println("Notas de 50: " + usar50);
            if (usar20 > 0) System.out.println("Notas de 20: " + usar20);
            if (usar10 > 0) System.out.println("Notas de 10: " + usar10);
        }

        estoques.set(indice, estoques.get(indice) - qtd);

        loja.set(indice, "Produto: " + nomes.get(indice) + " | Estoque: " + estoques.get(indice) + " | Preço: " + precos.get(indice));

        System.out.println("Venda realizada com sucesso!");
    }

    public void exibirSaldo() {
        double saldo = notas50 * 50 + notas20 * 20 + notas10 * 10;
        System.out.println("\nSaldo do caixa:");
        System.out.println("Notas de 50: " + notas50);
        System.out.println("Notas de 20: " + notas20);
        System.out.println("Notas de 10: " + notas10);
        System.out.println("Saldo total: R$ " + saldo);
    }
}

