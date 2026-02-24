package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

    @RestController
    @RequestMapping("/api")
    public class apicontroller {
        @PostMapping("/profile")
        public String profile(@RequestBody Map<String , String> body) {
            String nom = body.get("Nom");
            String prenom = body.get("Prenom");
            String groupe = body.get("Groupe");
            String annee = body.get("Annee");

            return String.format("Bonjour %s %s  de groupe %s %s", nom, prenom,groupe,annee);
        }
        @GetMapping("/convert")
        public String convert(@RequestParam double dt ,@RequestParam(defaultValue = "0.30") double rate){
            double euro =  dt * rate;
            return String.format(" %.2f DT =%.2f EUR",dt,euro);

        }
        @GetMapping("/access")
        public String access(@RequestHeader(value = "X-KEY", required = false) String key) {

            if ("DSI2".equals(key)) {
                return "Acces autorise";
            } else {
                return "Acces refuse";
            }
        }
        @PostMapping("/tva")
        public String tva(@RequestBody Map<String , Double> body){
            double prix=body.get("prix");
            double tva=body.get("tva");
            double ttc =prix+(prix*tva);
            double tvaper=tva*100;
            return  String.format("Prix= %.2f || TVA=%.2f || Total=%.2f",prix , tva ,ttc);
        }

    }