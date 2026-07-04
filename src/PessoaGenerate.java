import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class PessoaGenerate {
    public static void main(String[] args) {
        new PessoaGenerate().Extrair();
    }

    private void Extrair() {
        try {
            List<Pessoa> lst = new Pessoa().Selecionar();
            EscreverArquivo(lst);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void EscreverArquivo(List<Pessoa> lst) {
        String nomeArquivo = "pessoas.txt";

        try (FileWriter arquivo = new FileWriter(nomeArquivo)) {
            for (Pessoa pessoa : lst) {
                String linha = String.format("Id: %d - Nome: %s - Data Nascimento: %s%s",
                        pessoa.getId(), pessoa.getNome(), pessoa.getDataNascimento(), System.lineSeparator());
                arquivo.write(linha);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
