public class Principal {
    
    public static void main(String[] args) {
        System.out.println( "Instanciando um objeto Aluno...");
        Aluno joao = new Aluno();


        Aluno maria = new Aluno();
        maria.setNome ( "Maria da Silva");
        maria.setProntuario("123456");

        System.out.println("Aluno: " + joao.getProntuario() + "." + joao.getNome());
        System.out.println("Aluno: " + maria.getProntuario() + "." + maria.getNome());

    }
}
