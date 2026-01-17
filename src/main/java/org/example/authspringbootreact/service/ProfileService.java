package org.example.authspringbootreact.service;

import org.example.authspringbootreact.io.ProfileRequest;
import org.example.authspringbootreact.io.ProfileResponce;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfileService {
    ProfileResponce createProfile (ProfileRequest request);

}
