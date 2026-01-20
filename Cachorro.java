public class Cachorro extends Animal {
    private String Corpelo;

    public Cachorro(float peso, int idade, int membros, String Corpelo) {
        super(peso, idade, membros);
        this.Corpelo = Corpelo;
    }


    public String getCorpelo() {
        return Corpelo;
    }

    public void setCorpelo(String Corpelo) {
        this.Corpelo = Corpelo;
    }

    @Override
    public void emitirsom() {
        System.out.println("Auau");

    }
    @Override
    public String toString() {
        return super.toString() +
                ", Corpelo='" + Corpelo + '\'';
    }


}
