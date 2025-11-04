/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Felipe
 */
public class MainAluno {
    public static void main(String[] args) {
        Aluno a1 = new Aluno("Felipe", 20, "A001");
        Aluno a2 = new Aluno("Lucas", 0, "A002");
        a1.exibirDados();
        a2.exibirDados();
        a1.nome = "Felipe Silva";
        a1.matricula = "B123";
        System.out.println("Após modificações:");
        a1.exibirDados();
    }
}
