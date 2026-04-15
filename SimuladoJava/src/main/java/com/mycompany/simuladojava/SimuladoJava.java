/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.simuladojava;

/**
 *
 * @author Eduardo Garcia
 */

import java.util.Scanner;
import java.util.ArrayList;

class Pessoa {
    String nome, email, telefone, celular, genero, orcamento;
    int idade;
    
    public Pessoa(String nome, int idade, String email, String genero, String celular, String telefone, String orcamento) {
        this.nome = nome;
        this.idade = idade;
        this.email = email;
        this.genero = genero;
        this.celular = celular;
        this.telefone = telefone;
        this.orcamento = orcamento;
    }

    public void mostrarInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Email: " + email);
        System.out.println("M ou F: " + genero);
        System.out.println("Celular: " + celular);
        System.out.println("Telefone: " + telefone);
        System.out.println("Orcamento: " + orcamento);
        System.out.println("------------------------");
    }
}

public class SimuladoJava {

    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);
        ArrayList<Pessoa> listPessoas = new ArrayList<>();
        
        String opcao = "s";

        while (opcao.equalsIgnoreCase("s")) {
            System.out.println("Nome: ");
            String Nome = leia.nextLine();
            
            System.out.println("Idade: ");
            int Idade = Integer.parseInt(leia.nextLine());
            
            System.out.println("Email: ");
            String Email = leia.nextLine();
            
            System.out.println("Genero: ");
            String Genero = leia.nextLine();
            
            System.out.println("Celular: ");
            String Celular = (leia.nextLine());
            
            System.out.println("Telefone: ");
            String Telefone = leia.nextLine();
            
            System.out.println("Descreva Orcamento: ");
            String Orcamento = leia.nextLine();
            
            Pessoa p = new Pessoa(Nome, Idade, Email, Genero, Celular, Telefone, Orcamento);
            listPessoas.add(p);
            
            System.out.println("Deseja Cadastrar Outra Pessoa [s/n]");
            opcao = leia.nextLine();
        }

        System.out.println("\nDeseja ver as pessoas cadastradas? [s/n]");
        String ver = leia.nextLine();

        if (ver.equalsIgnoreCase("s")) {
            System.out.println("\n=== Pessoas Cadastradas ===");
            
            if (listPessoas.isEmpty()) {
                System.out.println("Nenhuma pessoa cadastrada.");
            } else {
                for (Pessoa pessoa : listPessoas) {
                    pessoa.mostrarInformacoes();
                }
            }
        }

        leia.close();
        System.out.println("Programa encerrado.");
    }
}