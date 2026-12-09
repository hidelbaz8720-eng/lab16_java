package com.example.annotations;

@Author(name = "Jean Dupont", date = "2024-05-20")
public class AnnotatedClass {
	@Log(message = "Initialisation", verbose = true)
	public void init() {
	    System.out.println("Init...");
	}
    public void afficherInfo() {
        System.out.println("Classe annotée par @Author");
    }
    
    public static void main(String[] args) {
        new AnnotatedClass().afficherInfo();
    }
}