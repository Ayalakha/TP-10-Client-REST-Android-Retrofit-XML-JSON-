package ma.projet.restclient.repository;

import java.util.ArrayList;
import java.util.List;

import ma.projet.restclient.api.CompteService;
import ma.projet.restclient.config.RetrofitClient;
import ma.projet.restclient.entities.Compte;
import ma.projet.restclient.entities.CompteList;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CompteRepository {
    private final CompteService compteService;
    private final String format;

    // Constructeur pour initialiser le service avec le type de convertisseur
    public CompteRepository(String converterType) {
        compteService = RetrofitClient.getClient(converterType).create(CompteService.class);
        this.format = converterType;
    }

    // Méthode pour récupérer tous les comptes
    public void getAllCompte(Callback<List<Compte>> callback) {
        if ("JSON".equals(format)) {
            Call<List<Compte>> call = compteService.getAllCompteJson();
            call.enqueue(callback);
        } else {
            Call<CompteList> call = compteService.getAllCompteXml();
            call.enqueue(new Callback<CompteList>() {
                @Override
                public void onResponse(Call<CompteList> call, Response<CompteList> response) {
                    if (response.isSuccessful()) {
                        // Convertir CompteList en List<Compte>
                        List<Compte> comptes = response.body() != null
                                && response.body().getComptes() != null
                                ? response.body().getComptes()
                                : new ArrayList<>();
                        callback.onResponse(null, Response.success(comptes));
                    } else {
                        // Propager l'erreur HTTP (404, 500, ...) à l'appelant
                        callback.onResponse(null, Response.error(response.code(), response.errorBody()));
                    }
                }

                @Override
                public void onFailure(Call<CompteList> call, Throwable t) {
                    // Propager l'erreur réseau / de parsing à l'appelant
                    callback.onFailure(null, t);
                }
            });
        }
    }

    // Méthode pour récupérer un compte par son ID
    public void getCompteById(Long id, Callback<Compte> callback) {
        compteService.getCompteById(id).enqueue(callback);
    }

    // Méthode pour ajouter un compte
    public void addCompte(Compte compte, Callback<Compte> callback) {
        compteService.addCompte(compte).enqueue(callback);
    }

    // Méthode pour mettre à jour un compte
    public void updateCompte(Long id, Compte compte, Callback<Compte> callback) {
        compteService.updateCompte(id, compte).enqueue(callback);
    }

    // Méthode pour supprimer un compte
    public void deleteCompte(Long id, Callback<Void> callback) {
        compteService.deleteCompte(id).enqueue(callback);
    }
}
