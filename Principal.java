public class Principal {
    
    public static void main(String[] args) {
        System.out.println( "Instanciando um objeto Aluno...");
        Aluno joao = new Aluno();
        joao.setNome ( "joao");
        joao.setProntuario("998877");

        Aluno maria = new Aluno();
        maria.setNome ( "Maria da Silva");
        maria.setProntuario("123456");

        Aluno jose = new Aluno("654321");
        jose.setNome ( "jose");

        Endereço xxx = new Endereço();
        xxx.setCep("13320000");
        xxx.setRua ("brasilandia");
        xxx.setNumero(2);

        System.out.println("o aluno " + joao.getNome()  + " mora na rua: " + xxx.getRua() + "de numero:" + xxx.getNumero() + " e de CEP: " + xxx.getCep ());
        System.out.println("Aluno: " +  joao.getNome()  + "." + joao.getProntuario());
        System.out.println("Aluno: " +  maria.getNome() + "." + maria.getProntuario());
        System.out.println("Aluno: " + jose.getNome() + "." + jose.getProntuario());

    }
}
