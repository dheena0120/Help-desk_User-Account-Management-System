package com.examly.springapp.service;

import com.examly.springapp.model.Profile;
import com.examly.springapp.repository.ProfileRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfileServiceImpl implements ProfileService {

    @Autowired
    private ProfileRepo profileRepo;

    @Override
    public Profile saveProfile(Profile profile) {
        return profileRepo.save(profile);
    }

    @Override
    public List<Profile> getAllProfiles() {
        return profileRepo.findAll();
    }

    @Override
    public Profile getProfileById(Long id) {
        return profileRepo.findById(id).orElse(null);
    }

    @Override
    public Profile updateProfile(Long id, Profile profile) {
        profile.setId(id);
        return profileRepo.save(profile);
    }

    @Override
    public void deleteProfile(Long id) {
        profileRepo.deleteById(id);
    }

    @Override
    public List<Profile> getProfilesByFirstName(String firstName) {
        return profileRepo.findByFirstName(firstName);
    }

    @Override
    public List<Profile> getProfilesByFirstNameAndAddress(String firstName, String address) {
        return profileRepo.findByFirstNameAndAddress(firstName, address);
    }
}