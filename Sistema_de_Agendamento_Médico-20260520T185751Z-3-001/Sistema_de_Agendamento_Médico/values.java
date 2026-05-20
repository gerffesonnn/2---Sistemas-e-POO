package Sistema_de_Agendamento_Médico;

import java.util.Random;
import java.util.Scanner;

class Paciente {
    String cpf;
    String nome;
    String especialidade;
    boolean cadastrado;

    Paciente(String cpf, String nome, String especialidade, boolean cadastrado) {
        this.cpf = cpf;
        this.nome = nome;
        this.especialidade = especialidade;
        this.cadastrado = cadastrado;
    }
}

class Agendamento {

    void agendarConsulta(Paciente paciente) {

        if (!paciente.cadastrado) {
            System.out.println("Paciente não cadastrado.");
            return;
        }

        Random random = new Random();

        String[] horarios = new String[3];

        // gera 3 horários aleatórios
        for (int i = 0; i < 3; i++) {

            int hora = random.nextInt(8) + 8; // 8 até 15
            int minuto;

            if (random.nextBoolean()) {
                minuto = 0;
            } else {
                minuto = 30;
            }

            horarios[i] = String.format("%02d:%02d", hora, minuto);
        }

        System.out.println("\nHorários disponíveis:");

        for (int i = 0; i < horarios.length; i++) {
            System.out.println((i + 1) + " - " + horarios[i]);
        }

        Scanner sc = new Scanner(System.in);

        System.out.print("\nEscolha um horário: ");
        int escolha = sc.nextInt();

        if (escolha >= 1 && escolha <= 3) {

            System.out.println("Consulta agendada com sucesso.");
            System.out.println("Horário marcado: " + horarios[escolha - 1]);

        } else {
            System.out.println("Opção inválida.");
        }
    }
}
