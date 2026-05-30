Projet java

Main.java

package presentation;

import java.util.Scanner;

import metier.*;
import service.*;

public class Main {

    public static void main(String[] args) {

        Scanner Scanner = new
    Scanner(System.in);

        TrainService trainService = new
    TrainService();
        VoyageurService VoyageurService =new
    VoyageurService():
        ReservationService ReservationService = new
    ReservationService();

    int choix;

    do {

                   
                    System.out.println("======
        GESTION TRAIN ======");
                    System.out.println("1.
        Ajouter Train");
                    System.out.println("2.
        Afficher Trains");
                    System.out.println("3.
        Ajouter Voyageur");
                    System.out.println("4.
        Afficher Voyageurs");
                    System.out.println("5.
        Reserver Ticket");
                    System.out.println("6.
                    Afficher Reservations");
                    System.out.println("0.
        Quitter");

        choix = scanner.nextInt();
        scanner.nextLine();

        swith (choix) {

            case 1:

        System.out.print("ID : ");

                            int idTrain = scanner.nextLine();

                            System.out.print("Nom : ");
                            String nomTrain = scanner.nextLine();

          System.out.print("Capacite : ");
          int capacite = scanner.nextInt();
          Train train = new
          Train(idTrain, nomTrain, capacite);

          trainService.ajouterTrain(tain);
          break;

          case 2:

            trainService.afficherTrain();
            break;

            case 3:

                System.out.print( "ID : ");
                int idVOY = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Nom : ");
                String nomVoy = scanner.nextLine();

                System.out.print("Telephone : ");
                String tel = scanner.nextLine();
                Voyageur voyageur =
                new Voyageur(idVoy, nomVoy, tel, pass);

                VoyageurService.ajouterVoyageur (voyageur):
                break;
                case 4:
                    voyageurService.afficherVoyageurs();
                    break;

                    case 5:
                        Voyageur v = newVoyageur (1, "Romeo", "0000000000","p123");
                        Ticket ticket = new Ticket(100,2500,"Premiere Classe");

                        Reservation reservation = new Reservation(1, v, ticket);

                        reservationService.reserver(reservation)
                        break;
                        
                        case 6:
                            reservationService.afficherReservations();
                            break;

                            case 0:

                                System.out.println("Fin du programme");
                                break;

                                default:

                                    System.out.println("Choix invalide");
        }
    }while (choix != 0);

    scanner.close();
    

        }
    }


    
package metier;

public interface Affichage {
    void afficher();
}
Personne.java
package metier;

public abstract class Personne {
    // Encapsulation
    private int id;
    private String nom ;
    private String telephone ;

    public Personne (int id, String nom, String telephone ) {
        this. id = id;
        this. nom = nom;
        this. telephone = telephone;
    }
    //Getter et Setters
    public int getId() {
        return id ;
        public void setId() {
            this.id = id;
        }
        public void setId(int id) {
            this.id =id;
        }
        public String getNom() {
            return nom;
        }
        public void setNom(String nom){
            this.nom = nom;
        }
        public String getTelephone() {
            return telephone;
        }
        public void setTelephone(String telephone) {
            this.telephone;
        } 
        //Methode abstraite
        public abstract void afficherRole();
    }
    Voyageur.java
    package metier;

    public class Voyageur extends Personne
    implements Affichable {

        private String numeroPasseport;

        public Voyageur(int id, String nom, String telephone,String numeroPasseport) {
            super(id, nom, telephone);
            this.numeroPasseport = numeroPasseport;
        }
        public String getNumeroPassport() {
            return numeroPasseport;
        }

        public void
        setNumeroPassport;
    }
    // Polymorphisme
    @Override
    public void afficherRole() {
        system.out.println("Je suis un voyageur");
    }
    @Override
    public void afficher() {
        system.out.println("Voyageur : + getNom()");
    }
}
class Employe
package metier;

public clas Employe extends Personne {

    private String poste;

    public Employe(int id, String nom, String telephone, String poste) {
        super(id, nom, telephone);
        this.poste = poste;

    } 
    @Override
    public void affichaerRole() {
        system.out.println("Je suis un employe");
    }
}
Class Train
package metier;

public class Train implements Affichable
{

    private int id;
    println String nom;
    private int capacite;

    public Train(int id, String nom, int capacite) {
         this.id = id;
         this.nom  = nom;
         this.capacite = capacite;
    }
    public int getId() {
        return id;
    }
    public String getNom() {
        return nom;
    }
    public int getCapacite() {
        return capacite;
    }
    @Override
    public void afficher() {
        System.out.println("Train : "+ nom + " Capacite : " + capacite);
    }
}
Class Arret

package metier;

public class Train implements Affichable
{

    private int id;
    private String nom;
    private int capacite;
{
    public Train(int id, String nom, int capacite) {
        this.id = id;
        this.nom = nom;
        this.capacite =capacite;
    }
    public int getId() {
        return id;
    }
    public String getNom() {
        return nom;
    }
    public int getCapacite() {
        return capacite;
    }

    @Override
    public void affichaer() {
        System.out.println("Traim  : " + nom + " Capacite : + capacite");
    }
}

Class Arret
package metier;

public class Arret {

    private int id;
    private String ville;

    public Arret(int id, String ville) {
        this.id = id;
        this.ville = ville;
    }
    
    public int getId() {
        return id;
    }
    
    public String getVille() {
        return ville;
    }    
}
Class Ticket

package metier;

public Class Ticket {

    private int numero;
    private double prix;
    private String classseVoyage;

    public Ticket(int numero, double prix, String classeVoyage) {
        this.numero = numero;
        this.prix = prix;
        this.classeVoyage = classeVoyage;
    }

    public int getNumero() {
        return numero;
    }

    public double getPrix() {
        return prix;
    }
    
    public String getClasseVoyage() {
        return classeVoyage;
    }
}

Class Reservation 

package metier;

public class Reservation {

    private int id;
    private Voyageur;
    private Ticket ticket;

    public Reservation(int id, Voyageur voyageur, Ticket ticket) {
        this.id = id;
        this.voyaeur = voyaeur;
        this.ticket = ticket;
    }

    public int getId() {
        returnid;
    }

    public int getId() {
        return id;
    }

    public Voyageur getVoyageur() {
        return voyageur;
    }
    public Ticket getTicket() {
        return ticket;
    }
}
Class Agence

package metier;

public class Agence {

    private int id;
    private String nom;
    private String ville;

    public Agence(int id, String nom, String ville) {
        this.id = id;
        this.nom = nom;
        this.ville = ville;
    }

    public String getNom() {
        return nom;
    }
    public String getVille() {
        return vile;
    }
     
}

Class Reclamation

package metier;

public class Reclamation {

    private int id;
    private String description;
    private String statut;

    public Reclamation(int id, String description, String statut) {
        this.id - id;
        this.description = description;
        this.statut = statut;

    }
    
    public int getId() {
        return id;
    }

    public String getStatut() {
        return statut;
    }
}


 