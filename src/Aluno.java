/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Felipe
 */
public class Aluno {
    public String nome;
    private int idade;
    protected String matricula;

    public Aluno(String nome, int idade, String matricula) {
        this.nome = nome;
        this.idade = idade;
        this.matricula = matricula;
        validarIdade();
    }
    public void exibirDados() {
        System.out.println("Aluno: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Idade: " + idade);
    }
    private void validarIdade() {
        if (idade > 0) {
            System.out.println("Idade válida.");
        } else {
            System.out.println("Idade inválida!");
        }
    }
}
