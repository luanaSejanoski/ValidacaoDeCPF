import java.util.Scanner;

public class CPF {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um CPF: ");

        String cpf = scanner.next();

        validaCpf(cpf);

        scanner.close();
    }

    //função para validar CPF
    public static void validaCpf(String cpf){
    int soma = 0;
    int resto, digVerificador;
    boolean iguais = true;

    //verifica se o CPF possui 11 dígitos
    if(cpf.length() != 11){
        System.out.println("CPF inválido!");
        return;
    }

    //verifica se o CPF contém apenas números 
    for(int i = 0; i < 11; i++){
        if(!Character.isDigit(cpf.charAt(i))){//verifica se o caracter é um número
            System.out.println("CPF inválido (contém caracteres inválidos)");
            return;
        }
    }

    //verifica se todos os dígitos do CPF são iguais ao primeiro dígito.
    for(int i = 1; i < 11; i++){
        if(cpf.charAt(i) != cpf.charAt(0)){
            iguais = false;
            break;
        }
    }
    
    //exibe mensagem
    if(iguais){
        System.out.println("CPF inválido (digitos iguais)");
        return;
    }

    //calcula primeiro dígito verificador
    for(int i = 0; i < 9; i++){
    soma += (cpf.charAt(i) - '0') * (10 - i);       
    }

    resto = soma % 11;
    if(11 - resto > 9){
        digVerificador = 0;
    }else{
        digVerificador = 11 - resto;
    }

    //compara o primeiro dígito verificador com o do CPF
    if((cpf.charAt(9) - '0') != digVerificador){
        System.out.println("CPF inválido!");
        return;
    }

    //calcula segundo dígito verificador
    soma = 0;
    for(int i = 0; i < 10; i++){
        soma += (cpf.charAt(i) - '0') * (11 - i);
    }
    
    resto = soma % 11;
    if(11 - resto > 9){
        digVerificador = 0;
     }else{
        digVerificador = 11 - resto;
    }

    //compara o segundo dígito verificador com o do CPF
    if((cpf.charAt(10) - '0') != digVerificador){
        System.out.println("CPF inválido!");
        return;
    }

    //exibe mensagem se o CPF for válido
    System.out.println("CPF válido");
    }

}

