import java.util.Scanner;

public class ProjetoUm
{
    public static void main(String[] args)
    {
        int numero_inteiro;
        int contador_positivo;
        int contador_negativo;
        int par_positivo = 0;
        int impar_positivo = 0;
        int soma_positivo = 0;
        double media_positivo = 0;
        int par_negativo = 0;
        int impar_negaito = 0;
        int soma_negativa = 0;
        double media_negativa = 0;

        Scanner entrada = new Scanner (System.in);

        System.out.printf ("Digite um número inteiro: ");
        numero_inteiro = entrada.nextInt();

        if (numero_inteiro > 0)
        {
            if (numero_inteiro % 2 == 0)
            {
                for (contador_positivo = 2; contador_positivo <= numero_inteiro; contador_positivo += 2)
                {
                    System.out.printf ("%d\n", contador_positivo);
                    if (contador_positivo % 2 == 0)
                    {
                        par_positivo++;
                        soma_positivo = soma_positivo + contador_positivo;
                    }
                }
                System.out.printf ("O número de pares é: %d\n", par_positivo);
                System.out.printf ("A soma deles é: %d\n", soma_positivo);
                media_positivo = soma_positivo / par_positivo;
                System.out.printf ("A média dos números pares é: %.2f", media_positivo);
            }
            else
            {
                for (contador_positivo = 1; contador_positivo <= numero_inteiro; contador_positivo += 2)
                {
                    System.out.printf ("%d\n", contador_positivo);
                    if (contador_positivo % 2 != 0)
                    {
                        par_positivo++;
                        soma_positivo = soma_positivo + contador_positivo;
                    }
                }
                System.out.printf ("O número de ímpares é: %d\n",par_positivo);
                System.out.printf ("A soma deles é: %d\n", soma_positivo);
                media_positivo = soma_positivo / par_positivo;
                System.out.printf ("A média dos números pares é: %.2f", media_positivo);
            }

        }
        else if (numero_inteiro < 0)
        {
            if (numero_inteiro % 2 == 0)
            {
                for (contador_negativo = -2; contador_negativo >= numero_inteiro; contador_negativo -= 2)
                {
                    System.out.printf ("%d\n", contador_negativo);
                    if (contador_negativo % 2 == 0)
                    {
                        par_negativo++;
                        soma_negativa = soma_negativa + contador_negativo;
                    }

                }
                System.out.printf ("O número de ímpares pares é: %d\n", par_negativo);
                System.out.printf ("A soma deles é: %d\n", soma_negativa);
                media_negativa = soma_negativa/par_negativo;
                System.out.printf ("A média deles é: %.2f", media_negativa);
            }
            else
            {
                for (contador_negativo = -1; contador_negativo >= numero_inteiro; contador_negativo -=2)
                {
                    System.out.printf ("%d\n", contador_negativo);
                    if (contador_negativo %2 != 0)
                    {
                        par_negativo++;
                        soma_negativa = soma_negativa + contador_negativo;
                    }
                }
                System.out.printf ("O número de ímpares pares é: %d\n", par_negativo);
                System.out.printf ("A soma deles é: %d\n", soma_negativa);
                media_negativa = soma_negativa/par_negativo;
                System.out.printf ("A média deles é: %.2f", media_negativa);
            }
        }
        else
        {
            System.out.printf ("O número é zero\nEle não é positivo, nem negativo\nEle é neutro");
        }




    }
}
