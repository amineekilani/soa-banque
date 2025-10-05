package entities;

import java.sql.Date;

public class Compte
{
    private int numCompte;
    private Date dateCreation;
    private double solde;

    public Compte() {

    }
    public Compte(int numCompte, Date dateCreation, double solde) {
        this.numCompte = numCompte;
        this.dateCreation = dateCreation;
        this.solde = solde;
    }

    public int getNumCompte() {
        return numCompte;
    }
    public void setNumCompte(int numCompte) {
        this.numCompte = numCompte;
    }
    public Date getDateCreation() {
        return dateCreation;
    }
    public void setDateCreation(Date dateCreation) {
        this.dateCreation = dateCreation;
    }
    public double getSolde() {
        return solde;
    }
    public void setSolde(double solde) {
        this.solde = solde;
    }
}