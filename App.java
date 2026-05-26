import java.util.Scanner;

public class SistemaNotas {
    public static void exibirNotas(double[] notas) {
        System.out.println("--- Notas da Turma ---");
        for (int i = 0; i < notas.length; i++) {
            System.out.printf("Aluno %d: %.1f%n", i + 1, notas[i]);
        }
    }

    public static double calcularMedia(double[] notas) {
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        return soma / notas.length;
    }
    
    public static double maiorNota(double[] notas) {
        double maior = notas[0];
        for (double nota : notas) {
            if (nota > maior) {
                maior = nota;
            }
        }
        return maior;
    }

    public static int contarAprovados(double[] notas) {
        int aprovados = 0;
        for (double nota : notas) {
            if (nota >= 6.0) {
                aprovados++;
            }
        }
        return aprovados;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] notas = new double[5];

        System.out.println("=== Sistema de Notas ===");
        for (int i = 0; i < notas.length; i++) {
            System.out.printf("Digite a nota do aluno %d: ", i + 1);
            notas[i] = sc.nextDouble();
        }

        exibirNotas(notas);

        double media = calcularMedia(notas);
        System.out.printf("Média da turma: %.2f%n", media);

        double maior = maiorNota(notas);
        System.out.printf("Maior nota: %.1f%n", maior);

        int aprovados = contarAprovados(notas);
        System.out.printf("Alunos aprovados: %d%n", aprovados);

        sc.close();
    }
}
