# TP 26 — Microservice observable et résilient

## Test local dans IntelliJ

Ouvrir le projet Maven `lab-observable-resilient` avec Java 17. Démarrer Pricing Service, puis Book Service avec le profil `dev`.

![Pricing Service lancé dans IntelliJ](captures/00-intellij-pricing.png)

Pricing Service écoute sur le port 8082. Le paramètre `fail=true` déclenche la panne de test.

![Book Service lancé dans IntelliJ](captures/00-intellij-book.png)

Book Service démarre sur le port 8081 avec le profil `dev`.

![Actuator confirme la connexion H2 du profil dev](captures/01-actuator-h2.png)

Actuator confirme que la base H2 du profil local est disponible.

## Déploiement avec Podman Compose

Renseigner `DB_PASSWORD` dans un fichier local `.env`, puis lancer `podman-compose up -d --build`. Le port 3306 est déjà utilisé par MariaDB sur ce poste. Définir `MARIADB_HOST_PORT=13326` pour la composition.

![Actuator confirme la connexion MariaDB de la troisième instance](captures/02-actuator-mariadb.png)

Les instances de Book Service sur les ports 8081, 8083 et 8084 accèdent à la même base MariaDB.

## Emprunts sur plusieurs instances

![Curl affiche une réponse 409 après épuisement du stock](captures/03-stock-epuise.png)

Trois emprunts réussissent. La demande suivante reçoit HTTP 409 quand le stock de Dune est à zéro.

## Prix de secours

![Curl affiche un emprunt réussi avec un prix de zéro](captures/04-prix-de-secours.png)

Pricing Service est arrêté. Book Service utilise Resilience4j et l’emprunt de Fondation réussit avec un prix de secours de zéro.

## Persistance des données

![Dune et Fondation retrouvés après relance de la composition](captures/05-volume-mariadb.png)

Le volume MariaDB conserve les deux livres et leur stock après la relance.
