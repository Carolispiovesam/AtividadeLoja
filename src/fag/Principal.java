package fag;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {

				Scanner scanner = new Scanner(System.in);
				SistemaLoja sisloja= new SistemaLoja();
				int opcao;

				do {
					System.out.println("\nMENU\n");
					System.out.println("1 - Cadastrar Produtos");
					System.out.println("2 - Listar Produtos");
					System.out.println("3 - Realiza Venda");
					System.out.println("4 - Exibir Saldo do Caixa e Quantidade de Notas");
					System.out.println("5 - Sair");
					System.out.print("\nEscolha uma opção: ");

					opcao = scanner.nextInt();
					scanner.nextLine();

					if (opcao == 1) {
						sisloja.cadastrarProduto();
					}
					else if(opcao == 2) {
						sisloja.listarProdutos();
					}
					else if(opcao == 3) {
						sisloja.realizarVenda();
					}
					else if(opcao == 4) {
						sisloja.exibirSaldo();
					}

					else if (opcao == 5) {
						System.out.println("Você saiu do sistema da loja!");
					}

					else {
						System.out.println("Opção inválida. Tente novamente.\n");
					}

				} while (opcao != 5);

				scanner.close();
			}

	}

