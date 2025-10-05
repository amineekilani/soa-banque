package services;

import java.util.List;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;

import dao.DaoCompte;
import entities.Compte;

@WebService(serviceName="BanqueWS")
public class BanqueService {

    private DaoCompte dao = new DaoCompte();

    @WebMethod(operationName="ConversionEuroToDT")
    public double conversion(@WebParam(name="montant") double mt) {
        return mt * 3.3;
    }

    @WebMethod
    public String test() {
        return "Test BanqueService OK";
    }

    @WebMethod
    public Compte getCompte(@WebParam(name="numero") int num) {
        return dao.getCompteByNumero(num);
    }

    @WebMethod
    public List<Compte> getComptes() {
        return dao.getAllComptes();
    }
}