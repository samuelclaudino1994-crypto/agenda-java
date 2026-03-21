import java.util.ArrayList;

public class Agenda {
    ArrayList<Contato> contatos = new ArrayList<>();

    
    public void adicionarContato(Contato c) {
        contatos.add(c); 
    }

    
    public void listarContatos() {
        if (contatos.isEmpty()) {
            System.out.println("Agenda vazia!");
        } else {
            for (Contato c : contatos) {  
                c.exibir();              
            }
        }
    }
}