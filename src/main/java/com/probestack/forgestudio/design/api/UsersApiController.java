package com.probestack.forgestudio.design.api;

import com.probestack.forgestudio.design.model.CreateUserRequest;
import java.util.UUID;
import com.probestack.forgestudio.design.model.UpdateUserRequest;
import com.probestack.forgestudio.design.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import jakarta.validation.constraints.*;
import java.util.List;
import jakarta.annotation.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.probestack.forgestudio.design.service.UsersService;
import com.probestack.forgestudio.design.validation.GeneratedRequestValidator;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-19T13:21:52.855244747Z[GMT]")
@Controller
@RequestMapping("${openapi.sampleUserSpec.base-path:/users/v1}")
public class UsersApiController implements UsersApi {

    private static final Logger log = LoggerFactory.getLogger(UsersApiController.class);

    private final UsersService usersService;

    private final GeneratedRequestValidator generatedRequestValidator;

    @Autowired()
    public UsersApiController(UsersService usersService, GeneratedRequestValidator generatedRequestValidator) {
        this.usersService = usersService;
        this.generatedRequestValidator = generatedRequestValidator;
    }

    @Override()
    public ResponseEntity<User> createUser(@RequestBody() CreateUserRequest createUserRequest) {
        log.info("Processing createUser request");
        try {
            generatedRequestValidator.validate("createUser", createUserRequest);
            var response = usersService.createUser(createUserRequest);
            log.info("createUser completed successfully");
            return ResponseEntity.status(HttpStatus.CREATED).body(response.getBody());
        } catch (Exception e) {
            log.error("Failed to process createUser: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<Void> deleteUser(@PathVariable() UUID userId) {
        log.info("Processing deleteUser request");
        try {
            var response = usersService.deleteUser(userId);
            log.info("deleteUser completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process deleteUser: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<List<User>> getAllUsers() {
        log.info("Processing getAllUsers request");
        try {
            var response = usersService.getAllUsers();
            log.info("getAllUsers completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process getAllUsers: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<User> getUserById(@PathVariable() UUID userId) {
        log.info("Processing getUserById request");
        try {
            var response = usersService.getUserById(userId);
            log.info("getUserById completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process getUserById: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<User> updateUser(@PathVariable() UUID userId, @RequestBody() UpdateUserRequest updateUserRequest) {
        log.info("Processing updateUser request");
        try {
            generatedRequestValidator.validate("updateUser", updateUserRequest);
            var response = usersService.updateUser(userId, updateUserRequest);
            log.info("updateUser completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process updateUser: {}", e.getMessage(), e);
            throw e;
        }
    }
}
