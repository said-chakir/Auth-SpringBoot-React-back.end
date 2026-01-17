package org.example.authspringbootreact.io;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProfileRequest {
    private String name;
    private String email;
    private String password;
}
//Cette classe sert à recevoir les données que l’utilisateur envoie depuis le frontend