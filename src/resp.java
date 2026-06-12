import java.util.Scanner;

public class resp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Seja bem-vindo(a)!\nDigite Seu nome para começar: ");
        String nome_do_usuario = scanner.nextLine();
        System.out.println("Digite um numero para ver sua forma crescente é decrescente: ");
        int numero_do_usuario = scanner.nextInt();

    //Aqui transfiro as variaveis do main para meus metodos.
        crescente(numero_do_usuario);
        decrescente(numero_do_usuario);
        conversaonome(nome_do_usuario);
    }
    //metodo onde faço a contagem crescemte.
    public static void crescente (int numero_do_usuario) {
        for (int numero_de_repeticao = 0; numero_de_repeticao <= numero_do_usuario; numero_de_repeticao++) {
            System.out.println("\nCRESCENTE: "+numero_de_repeticao);
        }
    }
    //metodo onde faço a contagem decrescente.
    public static void decrescente (int numero_do_usuario) {
        for (int numero_de_repeticao = numero_do_usuario; numero_de_repeticao >= 0; numero_de_repeticao--) {
            System.out.println("\nDECRESCENTE: "+numero_de_repeticao);
            System.out.println();
        }
    }
    public static void conversaonome (String nome_do_usuario) {
    //usei o if para criar uma condição, logo depois uso o length para transformar em numeos
    //logo depois aplico a condição onde meu leng deve ser maior ou igual para validar a codiçao
    //depois uso o for para impor as condições é limitações é após isso coloco o print é mostro o nome é o loop
    //nas condições impostas
        if (nome_do_usuario.length() >= 6) {
            for (int numerodeletras = 0; numerodeletras < 2; numerodeletras++) {
                System.out.println(nome_do_usuario);

            }
            //aqui uso o else para imprimir na tela o nome somente uma vez.
        }else {
            System.out.println(nome_do_usuario);
        }
    }



}
