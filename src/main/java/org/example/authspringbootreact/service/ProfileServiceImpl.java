package org.example.authspringbootreact.service;

import lombok.RequiredArgsConstructor;
import org.example.authspringbootreact.entity.UserEntity;
import org.example.authspringbootreact.io.ProfileRequest;
import org.example.authspringbootreact.io.ProfileResponce;
import org.example.authspringbootreact.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProfileServiceImpl implements ProfileService {


    private final UserRepository userRepository;
    @Override
    public ProfileResponce createProfile(ProfileRequest request) {
        UserEntity newProfile = convertTouserEntity(request);
        newProfile=userRepository.save(newProfile);  // sauvegarde l'utilisateur dans la base
        return convertToProfileResponce(newProfile);
    }
    //UserEntity newProfile = convertTouserEntity(request);
    //Le frontend envoie : nom, email, mot de passe (ProfileRequest).
    //On transforme ça en objet que la base peut comprendre (UserEntity), avec :
    //userId généré automatiquement (UUID)
    //isAccountVerified = false
    //OTP vide, dates initialisées à 0




    private ProfileResponce convertToProfileResponce(UserEntity newProfile) {
        return ProfileResponce.builder()
                .userId(newProfile.getUserId())
                .name(newProfile.getName())
                .email(newProfile.getEmail())
                .isAccountVerified(newProfile.isAccountVerified())
                .build();
    }

    private UserEntity convertTouserEntity(ProfileRequest request) {
        return UserEntity.builder()
                .name(request.getName())
                .userId(UUID.randomUUID().toString())
                .name(request.getName())
                .password(request.getPassword())
                .isAccountVerified(false)
                .verifyOtpExpiryAt(null)
                .verifyOtpExpiryAt(0L)
                .resetOtp(null)
                .email(request.getEmail())
                .build();




    }
}
