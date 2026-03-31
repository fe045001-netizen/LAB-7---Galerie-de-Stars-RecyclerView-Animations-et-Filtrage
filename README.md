# StarsGallery2 – Galerie de Stars
# LAB 7 – RecyclerView, Animations et Filtrage

Cours : Programmation Mobile : Android avec Java

# Objectif

L’objectif de ce TP est de créer une application Android permettant d’afficher une galerie de stars (personnalités célèbres) sous forme de liste avec :

Images circulaires
Notes (RatingBar)
Filtrage dynamique par nom via une barre de recherche (SearchView)
Animations d’introduction

# L’apprenant découvre :

Le RecyclerView et le pattern ViewHolder
La gestion des adapters personnalisés
Les animations dans Android
L’utilisation de Glide pour le chargement d’images distantes
La mise en œuvre d’un filtrage dynamique

# Structure du projet

Le projet est organisé comme suit :
StarsGallery2/
├─ app/

│  ├─ src/main/java/com/example/starsgallery/

│  │  ├─ adapter/       # StarAdapter.java – Adapter RecyclerView avec filtrage et popup


│  │  ├─ beans/         # Star.java – Modèle de données Star


│  │  ├─ service/       # StarService.java – Singleton pour gérer les stars


│  │  ├─ ui/            # SplashActivity.java, ListActivity.java


│  ├─ res/

│  │  ├─ layout/        # XML layouts : activity_list.xml, star_item.xml, 


star_edit_item.xml, activity_splash.xml
│  │  ├─ menu/          # menu.xml – Barre de menu avec SearchView et partage
│  │  ├─ drawable/      # Images des stars, ic_launcher, ic_search

# Demo



https://github.com/user-attachments/assets/e5f19b7f-3137-4ed5-abb5-948e65eda30e

