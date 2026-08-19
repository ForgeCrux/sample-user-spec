package com.probestack.forgestudio.design.domain.repository;

import com.probestack.forgestudio.design.model.CreateUserRequest;
import java.lang.String;
import java.util.List;
import java.util.Optional;

/**
 * Persistence-neutral repository port for CreateUserRequest domain operations.
 */
public interface CreateUserRequestDomainRepository {
    CreateUserRequest save(CreateUserRequest createUserRequest);

    Optional<CreateUserRequest> findById(String id);

    List<CreateUserRequest> findAll();

    boolean existsById(String id);

    void deleteById(String id);

    long count();
}
