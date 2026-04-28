package com.example.demo.service;

import com.example.demo.model.Activity;
import com.example.demo.model.Registration;
import com.example.demo.model.User;
import com.example.demo.repository.ActivityRepository;
import com.example.demo.repository.RegistrationRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RegistrationService {

    @Autowired
    private RegistrationRepository registrationRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ActivityRepository activityRepository;

    public Registration saveRegistration(Long userId, Long activityId) {
        Optional<User> userOptional = userRepository.findById(userId);
        Optional<Activity> activityOptional = activityRepository.findById(activityId);

        if (userOptional.isEmpty() || activityOptional.isEmpty()) {
            throw new RuntimeException("User or Activity not found");
        }

        Registration registration = new Registration();
        registration.setUser(userOptional.get());
        registration.setActivity(activityOptional.get());
        registration.setStatus("REGISTERED");

        return registrationRepository.save(registration);
    }

    public List<Registration> getAllRegistrations() {
        return registrationRepository.findAll();
    }

    public List<Registration> getRegistrationsByUserId(Long userId) {
        return registrationRepository.findByUserId(userId);
    }
}
