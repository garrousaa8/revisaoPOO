public class Gato extends Animal {
    @Override
    public String emitirSom(String nome) {
        setRaca("Siamês");
        return super.emitirSom(nome + " da raça " + getRaca() + " miando");
    }
}
