package org.example.authspringbootreact.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Timestamp;

@Entity
@Table(name = "Tb_users")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String userId;
    private String name;
    private String password;
    @Column(unique = true)
    private String email;
    private String verifyOtp; // code OTP pour la vérification du compte
    private boolean isAccountVerified;// Indique si le compte est vérifié (true/false).
    private Long verifyOtpExpiryAt;// Timestamp d'expiration du code OTP de vérification.
    private String resetOtp;// code OTP pour la réinitialisation du mot de passe
    @CreationTimestamp
    @Column(updatable = false)
    private Timestamp createdAt; // Timestamp de création de l'utilisateur
    @UpdateTimestamp
    private Timestamp updatedAt;// Timestamp de la dernière mise à jour de l'utilisateur




}
