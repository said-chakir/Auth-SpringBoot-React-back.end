package org.example.authspringbootreact.io;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProfileResponce {
    private String userId;
    private String name;
    private String email;
    private Boolean isAccountVerified;
}
//Cette classe sert à envoyer des données depuis le backend vers le frontend après avoir créé ou récupéré un utilisateur.
