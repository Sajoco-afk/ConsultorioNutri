
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class ArquivoPaciente {

    // Salva um novo paciente
    public static void salvar(Paciente paciente) {

        try (FileWriter arquivo = new FileWriter("pacientes.txt", true);
             PrintWriter gravar = new PrintWriter(arquivo)) {

            gravar.println("Nome: " + paciente.getNome());
            gravar.println("CPF: " + paciente.getCpf());
            gravar.println("Telefone: " + paciente.getTelefone());
            gravar.println("Data: " + paciente.getData());

            gravar.println("Já é paciente: " +
                (paciente.isPaciente() ? "Sim" : "Não"));

            gravar.println("Consulta realizada: " +
                (paciente.isConsultado() ? "Sim" : "Não"));

            gravar.println("Observações: " +
                (paciente.getObservacoes() == null ? "" : paciente.getObservacoes()));

            gravar.println("-------------------------");

        } catch (IOException erro) {
            System.out.println("Erro ao salvar paciente: " + erro.getMessage());
        }
    }

    // Carrega os pacientes salvos
    public static ArrayList<Paciente> carregar() {

        ArrayList<Paciente> pacientes = new ArrayList<>();

        try (BufferedReader leitor =
                new BufferedReader(new FileReader("pacientes.txt"))) {

            String linha;

            while ((linha = leitor.readLine()) != null) {

                if (linha.startsWith("Nome: ")) {

                    Paciente paciente = new Paciente();

                    paciente.setNome(linha.substring(6).trim());

                    String cpf = leitor.readLine();
                    String telefone = leitor.readLine();
                    String data = leitor.readLine();
                    String pacienteAntigo = leitor.readLine();
                    String consultaRealizada = leitor.readLine();

                    if (cpf == null || telefone == null || data == null
                            || pacienteAntigo == null || consultaRealizada == null) {
                        break;
                    }

                    paciente.setCpf(cpf.substring(5).trim());
                    paciente.setTelefone(telefone.substring(10).trim());
                    paciente.setData(data.substring(6).trim());

                    paciente.setPaciente(
                        pacienteAntigo.substring(
                            pacienteAntigo.indexOf(":") + 1
                        ).trim().equalsIgnoreCase("Sim")
                    );

                    paciente.setConsultado(
                        consultaRealizada.substring(
                            consultaRealizada.indexOf(":") + 1
                        ).trim().equalsIgnoreCase("Sim")
                    );

                    // Compatibilidade com registros antigos
                    String observacoes = leitor.readLine();

                    if (observacoes != null && observacoes.startsWith("Observações: ")) {
                        paciente.setObservacoes(observacoes.substring(12).trim());
                        leitor.readLine(); // Pula a linha separadora
                    } else {
                        paciente.setObservacoes("");
                        // Se a linha já era a separadora, ela foi consumida.
                    }

                    pacientes.add(paciente);
                }
            }

        } catch (IOException erro) {
            System.out.println("Erro ao carregar pacientes: " + erro.getMessage());
        }

        return pacientes;
    }

    // Atualiza todos os registros do arquivo
    public static void atualizarArquivo(ArrayList<Paciente> pacientes) {

        try (FileWriter arquivo = new FileWriter("pacientes.txt", false);
             PrintWriter gravar = new PrintWriter(arquivo)) {

            for (Paciente paciente : pacientes) {

                gravar.println("Nome: " + paciente.getNome());
                gravar.println("CPF: " + paciente.getCpf());
                gravar.println("Telefone: " + paciente.getTelefone());
                gravar.println("Data: " + paciente.getData());

                gravar.println("Já é paciente: " +
                    (paciente.isPaciente() ? "Sim" : "Não"));

                gravar.println("Consulta realizada: " +
                    (paciente.isConsultado() ? "Sim" : "Não"));

                gravar.println("Observações: " +
                    (paciente.getObservacoes() == null ? "" : paciente.getObservacoes()));

                gravar.println("-------------------------");
            }

        } catch (IOException erro) {
            System.out.println("Erro ao atualizar arquivo: " + erro.getMessage());
        }
    }
}
