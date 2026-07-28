package br.com.senaimg.roster_personagens.controllers;


import br.com.senaimg.roster_personagens.entities.Atirador;
import br.com.senaimg.roster_personagens.entities.LutadorCorpoACorpo;
import br.com.senaimg.roster_personagens.entities.Personagem;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/personagens")
public class PersonagemController {
    @GetMapping("/todos")
    public List<Personagem> personagens() {

        List<Personagem> personagens = new ArrayList<>();

        String path = "C:\\tekken\\personagens_db.csv.txt";
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String linha;

            while ((linha = br.readLine()) != null) {
                String[] vectL = linha.split(";");
                Integer forcaBase = null;

                try {
                    forcaBase = Integer.parseInt(vectL[2]);
                } catch (NumberFormatException e) {
                    System.out.println(e.getMessage());
                }

                if (linha.charAt(0) == 'L') {
                    personagens.add(new LutadorCorpoACorpo(vectL[1], forcaBase, vectL[3]));

                } else if (linha.charAt(0) == 'A') {
                    personagens.add(new Atirador(vectL[1], forcaBase, vectL[3]));

                }
            }
        } catch (IOException e) {

            System.out.println("Error: " + e.getMessage());
        }
        return personagens;
    }

    @GetMapping("/categoria/{tipo}")
    public String filtrarPorCategoria(@PathVariable String tipo) {

        List<Personagem> listaPersonagens = new ArrayList<>();


        List<Personagem> perso = personagens();

        for (Personagem character : perso) {

            if (tipo.equalsIgnoreCase("atirador") && character instanceof Atirador) {

                listaPersonagens.add(character);

            } else if (tipo.equalsIgnoreCase("lutador") && character instanceof LutadorCorpoACorpo) {

                listaPersonagens.add(character);

            }
        }

        return listaPersonagens.toString();
    }
}
