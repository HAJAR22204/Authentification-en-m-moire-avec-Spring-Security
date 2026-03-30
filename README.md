# Auth Demo — Spring Security In-Memory Authentication

Projet Spring Boot illustrant la mise en place d'une authentification en mémoire avec gestion des rôles via Spring Security 6.

---

## Stack technique

- Java 17
- Spring Boot 3.3.4
- Spring Security 6.3.3
- Thymeleaf 3.1.2
- Maven

---

## Structure du projet
```
auth-demo/
├── src/main/java/ma/fstg/security/
│   ├── AuthDemoApplication.java
│   ├── config/
│   │   └── AppSecurityConfig.java
│   └── controller/
│       └── AppController.java
└── src/main/resources/
    └── templates/
        └── login.html
```

## Lancement
```bash
mvn spring-boot:run
```

L'application démarre sur `http://localhost:8080`.

---

## Comptes disponibles

| Identifiant | Mot de passe | Rôle |
|---|---|---|
| `member` | member2024 | USER |
| `manager` | manager2024 | ADMIN |

---

## Routes et contrôle d'accès

| Route | Rôle requis |
|---|---|
| `/login` | Public |
| `/home` | Tout utilisateur authentifié |
| `/member/space` | USER ou ADMIN |
| `/admin/panel` | ADMIN uniquement |
| `/logout` | Tout utilisateur authentifié |

---

## Résultats observés

### Page de connexion — `/login`

<img width="1920" height="1080" alt="Capture d’écran (1756)" src="https://github.com/user-attachments/assets/f7d94826-740d-4e73-9bf1-32c2413ddc9c" />

Spring Security intercepte toutes les requêtes non authentifiées et redirige automatiquement vers `/login`. La page de connexion est personnalisée via un template Thymeleaf avec un formulaire `POST` vers `/login` géré nativement par Spring Security. Les erreurs d'authentification et les messages de déconnexion sont affichés dynamiquement via les paramètres `?error` et `?logout`.

### Authentification réussie — `/home`

<img width="1920" height="1080" alt="Capture d’écran (1757)" src="https://github.com/user-attachments/assets/b7a96b4c-de42-4682-94ca-604e8801ec3e" />

Après une connexion valide, Spring Security valide les identifiants contre l'`InMemoryUserDetailsManager`, crée une session et redirige vers `/home`. La page affiche la confirmation d'authentification. Les mots de passe sont encodés avec `BCryptPasswordEncoder`, contrairement à l'approche `{noop}` utilisée en développement naïf.

### Contrôle d'accès par rôle

Le filtre `SecurityFilterChain` évalue le rôle de l'utilisateur connecté à chaque requête. Un `member` (rôle USER) accède à `/member/space` mais reçoit un `403 Forbidden` sur `/admin/panel`. Un `manager` (rôle ADMIN) accède aux deux routes sans restriction. Ce comportement est entièrement déclaratif via `authorizeHttpRequests()`, sans logique conditionnelle dans les contrôleurs.

### Déconnexion

Spring Security invalide la session HTTP et supprime le cookie `JSESSIONID` à la réception d'un `POST /logout`. L'utilisateur est redirigé vers `/login?logout`, ce qui déclenche l'affichage du message de déconnexion dans le formulaire.

---

## Points clés de l'implémentation

**Encodage des mots de passe** — `BCryptPasswordEncoder` est utilisé à la place de `{noop}`. Chaque mot de passe est haché avec un salt aléatoire, ce qui rend impossible la récupération du mot de passe original même en accédant à la mémoire de l'application.

**Séparation des responsabilités** — La configuration de sécurité est isolée dans `AppSecurityConfig`, les contrôleurs ne contiennent aucune logique d'authentification ou d'autorisation.

**Stateless vs Stateful** — L'application utilise les sessions HTTP par défaut (stateful). Spring Security stocke le contexte de sécurité en session après chaque authentification réussie.

---

## Limites de cette approche

L'authentification en mémoire est adaptée uniquement à des fins pédagogiques ou de prototypage. En production, les utilisateurs doivent être persistés en base de données via une implémentation custom de `UserDetailsService` connectée à un `UserRepository`.
