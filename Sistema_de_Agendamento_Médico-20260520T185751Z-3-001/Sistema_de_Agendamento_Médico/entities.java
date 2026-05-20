package Sistema_de_Agendamento_Médico;
import java.util.Random;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("CPF: ");
        String cpf = sc.nextLine();

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Especialidade desejada: ");
        String especialidade = sc.nextLine();

        System.out.print("Paciente cadastrado? (true/false): ");
        boolean cadastrado = sc.nextBoolean();

        Paciente paciente = new Paciente(cpf, nome, especialidade, cadastrado);

        Agendamento agendamento = new Agendamento();

        agendamento.agendarConsulta(paciente);
    }
}
