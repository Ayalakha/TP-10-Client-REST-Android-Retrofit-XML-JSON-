# TP 10 : Client REST Android avec Retrofit (XML & JSON)

Application Android (`restclient`, package `ma.projet.restclient`) qui consomme le service REST
`/banque/comptes` (TP 8, Spring Boot, port 8082) pour gérer des comptes bancaires (CRUD).

- **Retrofit 2.9** avec convertisseurs **Gson** (JSON) et **Simple XML** (XML)
- Choix du format JSON / XML pour l'affichage de la liste
- Ajout, modification et suppression via des boîtes de dialogue
- `RecyclerView` + `CompteAdapter`

## Lancer le projet

1. Démarrer le serveur Spring Boot du TP 8 (`http://localhost:8082`).
2. Ouvrir le dossier `restclient` dans Android Studio.
3. Lancer l'application sur un émulateur : le serveur est joignable à `http://10.0.2.2:8082/`.

## Structure

```
restclient/app/src/main/java/ma/projet/restclient/
├── MainActivity.java
├── adapter/CompteAdapter.java
├── api/CompteService.java
├── config/RetrofitClient.java
├── entities/Compte.java, CompteList.java
└── repository/CompteRepository.java
```
