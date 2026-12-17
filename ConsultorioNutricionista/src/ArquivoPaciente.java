
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class ArquivoPaciente {

    // Método para salvar os dados do paciente
    public static void salvar(Paciente paciente) {

        try (FileWriter arquivo =
                new FileWriter("pacientes.txt", true);
             PrintWriter gravar =
                new PrintWriter(arquivo)) {

            gravar.println("Nome: " + paciente.getNome());
            gravar.println("CPF: " + paciente.getCpf());
            gravar.println("Telefone: " + paciente.getTelefone());
            gravar.println("Data: " + paciente.getData());

            gravar.println("Já é paciente: " +
                (paciente.isPaciente() ? "Sim" : "Não"));

            gravar.println("Consulta realizada: " +
                (paciente.isConsultado() ? "Sim" : "Não"));

            gravar.println("-------------------------");

        } catch (IOException erro) {

            System.out.println(
                "Erro ao salvar paciente: " + erro.getMessage()
            );
        }
    }

    // Método para carregar os pacientes salvos
    public static ArrayList<Paciente> carregar() {

        ArrayList<Paciente> pacientes = new ArrayList<>();

        try (BufferedReader leitor =
                new BufferedReader(new FileReader("pacientes.txt"))) {

            String linha;

            while ((linha = leitor.readLine()) != null) {

                if (linha.startsWith("Nome: ")) {

                    Paciente paciente = new Paciente();

                    paciente.setNome(linha.substring(6));

                    String cpf = leitor.readLine();
                    String telefone = leitor.readLine();
                    String data = leitor.readLine();
                    String pacienteAntigo = leitor.readLine();
                    String consultaRealizada = leitor.readLine();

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

                    // Pula a linha separadora
                    leitor.readLine();

                    // Adiciona o paciente à lista
                    pacientes.add(paciente);
                }
            }

        } catch (IOException erro) {

            System.out.println(
                "Erro ao carregar pacientes: " + erro.getMessage()
            );
        }

        return pacientes;
    }
    
    public static void atualizarArquivo(ArrayList<Paciente> pacientes) {
        
        try (FileWriter arquivo =
                new FileWriter("pacientes.txt", false);
                PrintWriter gravar =
                        new PrintWriter(arquivo)) {
            
            for (Paciente paciente : pacientes) {
                
                gravar.println("Nome: " + paciente.getNome());
                gravar.println("CPF: " + paciente.getCpf());
                gravar.println("Telefone: "+ paciente.getTelefone());
                gravar.println("Data: " + paciente.getData());
                
                gravar.println("Já é paciente: " +
                        (paciente.isPaciente() ? "Sim" : "Não"));
                
                gravar.println("Consuta realizada: " +
                        (paciente.isConsultado() ? "Sim" : "Não"));
                
                gravar.println("-----------------------------------");
            }
        } catch (IOException erro){
            System.out.println("Erro ao atualizar aquivos: " + erro.getMessage());
        }
    }
}
