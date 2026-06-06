<<<<<<< HEAD
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("i = " + i);
        }
    }
=======
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

// Classe que representa um time
class Time {
    private String nome;
    private int pontos;
    private int golsFeitos;
    private int golsSofridos;

    public Time(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public int getPontos() {
        return pontos;
    }

    public int getSaldoGols() {
        return golsFeitos - golsSofridos;
    }

    public void adicionarGolsFeitos(int gols) {
        golsFeitos += gols;
    }

    public void adicionarGolsSofridos(int gols) {
        golsSofridos += gols;
    }

    public void adicionarPontos(int pontos) {
        this.pontos += pontos;
    }

    @Override
    public String toString() {
        return String.format("%-15s | %7d | %6d",
                nome, pontos, getSaldoGols());
    }
}

// Classe responsável por processar o campeonato
class Campeonato {
    private Map<String, Time> times = new HashMap<>();

    public void processarArquivo(String caminhoArquivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(caminhoArquivo))) {

            String linha;

            while ((linha = br.readLine()) != null) {

                // Exemplo:
                // 1,Flamengo,Palmeiras,2x1
                String[] dados = linha.split(",");

                String timeA = dados[1];
                String timeB = dados[2];
                String resultado = dados[3];

                String[] gols = resultado.split("x");

                int golsA = Integer.parseInt(gols[0]);
                int golsB = Integer.parseInt(gols[1]);

                // Cria os times caso ainda não existam
                times.putIfAbsent(timeA, new Time(timeA));
                times.putIfAbsent(timeB, new Time(timeB));

                Time tA = times.get(timeA);
                Time tB = times.get(timeB);

                // Atualiza gols
                tA.adicionarGolsFeitos(golsA);
                tA.adicionarGolsSofridos(golsB);

                tB.adicionarGolsFeitos(golsB);
                tB.adicionarGolsSofridos(golsA);

                // Atualiza pontuação
                if (golsA > golsB) {
                    tA.adicionarPontos(3);
                } else if (golsB > golsA) {
                    tB.adicionarPontos(3);
                } else {
                    tA.adicionarPontos(1);
                    tB.adicionarPontos(1);
                }
            }

        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }
    }

    public void exibirTabela() {

        List<Time> tabela = new ArrayList<>(times.values());

        // Ordenação:
        // 1º Pontos
        // 2º Saldo de gols
        tabela.sort((t1, t2) -> {
            if (t2.getPontos() != t1.getPontos()) {
                return t2.getPontos() - t1.getPontos();
            }
            return t2.getSaldoGols() - t1.getSaldoGols();
        });

        // Cabeçalho
        System.out.println("+----+-----------------+---------+--------+");
        System.out.println("| #  | Time            | Pontos | Saldo |");
        System.out.println("+----+-----------------+---------+--------+");

        int posicao = 1;

        for (Time time : tabela) {
            System.out.printf("| %-2d | %-15s | %-7d | %-6d |\n",
                    posicao,
                    time.getNome(),
                    time.getPontos(),
                    time.getSaldoGols());

            posicao++;
        }

        System.out.println("+----+-----------------+---------+--------+");
    }
}

// Classe principal
public class Main {

    public static void main(String[] args) {

        Campeonato campeonato = new Campeonato();

        // Caminho do arquivo
        campeonato.processarArquivo("jogos.txt");

        // Exibe tabela final
        campeonato.exibirTabela();
    }
>>>>>>> 62c1ac5 (att)
}