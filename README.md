# Jeu des Quatre Couleurs

## Contexte

Ce jeu a été fait en Java pour un TP à l'EPF par Alexandre Hannebicque et Andrea Lombardi (novembre 2026).
Je l'ai repris pour le TP GitHub, pour suivre les modifications du projet avec des commits.

## Objectifs

- Apprendre à utiliser GitHub sur un vrai projet
- Améliorer un peu le jeu, étape par étape

## Règles du jeu

Chaque joueur a une grille de 4x4. À chaque tour, deux couleurs sont tirées au hasard. Le joueur en choisit une et la place dans sa grille. L'adversaire place l'autre dans la sienne.

Quand un joueur aligne 4 pions de la même couleur (ligne, colonne ou diagonale), il gagne la médaille de cette couleur et sa grille est vidée.

- On gagne si on a les 4 médailles.
- On perd si sa grille est pleine.

## Fonctionnalités réalisées

- Jouer seul contre l'ordinateur ou à deux
- Grille affichée en couleur
- Vérification des saisies (le jeu ne plante plus si on tape une lettre)
- Affichage des médailles après chaque tour
- Fin de partie corrigée dans le mode à deux joueurs

## Technologies utilisées

- Java
- NetBeans
- Git et GitHub (GitHub Desktop)

## Ouvrir et lancer le jeu

1. Télécharger le projet depuis GitHub
2. Dans NetBeans : File > Open Project, puis choisir le dossier `TpJEU`
3. Lancer avec Run

Le code est dans `TpJEU/src/tpjeu`.
