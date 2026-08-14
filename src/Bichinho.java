public class Bichinho {
    private String Nome;
    private int Fome;
    private int Energia;


    public String getnome(){
        return Nome;
    }
    public int getFome(){
        return Fome;
    }
    public int getEnergia(){
        return Energia;
    }


    public void setNome(String nome){
        this.Nome = nome;
    }
    public void setFome(int fome){
        this.Fome = fome;
    }
    public void setEnergia(int energia){
        this.Energia = energia;
    }

    public Bichinho(String nome, int fome, int energia) {
        Nome = nome;
        Fome = fome;
        Energia = energia;
    }
    public String getHumor(){
        int media = (Energia + (100 - Fome)) / 2;

        if (media >= 70){
            return "Feliz";
        } else if (media>= 40) {
            return "Normal";
        } else {
            return "Triste";
        }
    }
}