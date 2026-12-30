//Marcus Vinicius Ferraz Teixeira de Mendonça - 01545162 - Sistemas da informação
//Gabriel César Ferreira Guimarães - 01589747 - Engenharia da computação
//David Tavares De Oliveira Simões - 01590461 - Ciência da computação

package atividade_java;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        menu(new Funcionario(), new Horista(), new Mensalista());
    }

    public static void menu(Funcionario funcionario, Horista horista, Mensalista mensalista) {
        while (true) {
            String escolha = JOptionPane.showInputDialog("1 - Horista\n2 - Mensalista");
            if (escolha == null) return;
            escolha = escolha.trim();
            if (!escolha.matches("[12]")) continue;
            boolean porHora = escolha.equals("1");
            funcionario = porHora ? horista : mensalista;
            String nome = JOptionPane.showInputDialog("Digite seu nome:");
            if (nome == null) return;
            String idade = JOptionPane.showInputDialog("Digite sua idade:");
            if (idade == null) return;
            try {
                int anos = Integer.parseInt(idade.trim());
                if (anos < 0 || nome.trim().isEmpty()) throw new NumberFormatException();
                if (porHora) {
                    String entrada = JOptionPane.showInputDialog("Horas trabalhadas (R$ 6,82/h):");
                    if (entrada == null) return;
                    double horas = Double.parseDouble(entrada.replace(',', '.'));
                    if (horas < 0 || !Double.isFinite(horas * 6.82)) throw new NumberFormatException();
                    horista.setSalario(horas);
                }
                funcionario.setNome(nome.trim());
                funcionario.setIdade(anos);
            } catch (NumberFormatException erro) {
                JOptionPane.showMessageDialog(null, "Confira nome, idade e horas.");
                continue;
            }
            double salario = porHora ? horista.getSalario() : mensalista.getSalario();
            JOptionPane.showMessageDialog(null, String.format("Nome: %s%nIdade: %d%nSalário: R$ %.2f",
                    funcionario.getNome(), funcionario.getIdade(), salario));
            if (porHora) horista.realizarTarefa();
            else mensalista.realizarTarefa();
            return;
        }
    }
}
