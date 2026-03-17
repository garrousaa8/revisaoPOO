public class Cachorro extends Animal {
    @Override
    public String emitirSom(String nome) {
        setRaca("Shih-Tzu");
       return super.emitirSom(nome + " da raça " + getRaca() + " latindo");
    }
}
