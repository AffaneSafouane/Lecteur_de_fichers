package main;

import file.CsvFileReader;
import file.FileReadable;
import file.JsonFileReader;
import file.TextFileReader;
import java.io.IOException;

public class FileReader {

    public static void main(String[] args) {
        FileReadable lecteurTxt = new TextFileReader("test.txt");
        FileReadable lecteurCopie = new TextFileReader("test_copie.txt");
        FileReadable lecteurDiff = new TextFileReader("test_different.txt");

        System.out.println("========= LECTEUR TEXTE =========");
        try {
            System.out.println("--- Affichage normal de test.txt ---");
            lecteurTxt.displayForward();

            System.out.println("\n--- Affichage lignes inversées de test.txt ---");
            lecteurTxt.displayReverseLines();

            System.out.println("\n--- Affichage palindromique de test.txt ---");
            lecteurTxt.displayPalindromic();

            System.out.println("\n--- Comparaison de fichiers ---");

            boolean sontIdentiques = lecteurTxt.compare(lecteurCopie);
            System.out.println("test.txt est identique à test_copie.txt : " + sontIdentiques);

            boolean sontDifferents = lecteurTxt.compare(lecteurDiff);
            System.out.println("test.txt est identique à test_different.txt : " + sontDifferents);
        } catch (IOException e) {
            System.err.println("Une erreur d'entrée/sortie est survenue : " + e.getMessage());
            e.getStackTrace();
        }

        FileReadable lecteurCsv = new CsvFileReader("test.csv");
        System.out.println("\n========= LECTEUR CSV =========");
        try {
            lecteurCsv.displayForward();
        } catch (IOException e) {
            System.err.println("Erreur Csv: " + e.getMessage());
            e.getStackTrace();
        }

        FileReadable lecteurJson = new JsonFileReader("test.json");
        System.out.println("\n========= LECTEUR JSON =========");
        try {
            lecteurJson.displayForward();
        } catch (IOException e) {
            System.err.println("Erreur Json: " + e.getMessage());
            e.getStackTrace();
        }
    }
}