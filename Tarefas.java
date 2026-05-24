public class Tarefas {
    private static int contador = 1;
    private int id;
    private String titulo;
    private boolean concluida;




    public int getId(){
        return id;
    }

    public String getTitulo(){
        return titulo;
    }

    public  boolean isConcluida(){
        return concluida;
    }

    public void concluir(){
        this.concluida = true;
    }

    public Tarefas(String titulo, boolean concluida){
        this.id = contador++;
        this.titulo = titulo;
        this.concluida = concluida;
    }
}
