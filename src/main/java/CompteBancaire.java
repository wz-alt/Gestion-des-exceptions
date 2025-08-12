import org.example.FondsInsuffisantsException;

public class CompteBancaire {
    protected String numero;
    protected double solde;
    protected String titulaire;

    public CompteBancaire(String numero, String titulaire, double solde) {
        this.numero = numero;
        this.titulaire = titulaire;
        this.solde = solde;
    }

    public void deposer(double montant) {
        solde += montant;
    }

    public void retirer(double montant) throws FondInssufisantsException, FondsInsuffisantsException {
        if (montant > solde) throw new FondInssufisantsException("Fonds insuffisants");
        solde -= montant;
    }

    public void afficherSolde() {
        System.out.println("Solde du compte " + numero + " : " + solde);
    }

    public String getNumero() {
        return numero;
    }

    public double getSolde() {
        return solde;
    }
}

