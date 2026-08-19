package com.probestack.forgestudio.design.persistence.mongodb.adapter;

import com.probestack.forgestudio.design.domain.repository.CreateUserRequestDomainRepository;
import com.probestack.forgestudio.design.model.CreateUserRequest;
import com.probestack.forgestudio.design.persistence.mongodb.document.CreateUserRequestDocument;
import com.probestack.forgestudio.design.persistence.mongodb.repository.CreateUserRequestMongoRepository;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class CreateUserRequestMongoPersistenceAdapter implements CreateUserRequestDomainRepository {
    private final CreateUserRequestMongoRepository repository;

    public CreateUserRequestMongoPersistenceAdapter(CreateUserRequestMongoRepository repository) {
        this.repository = repository;
    }

    @Override
    public CreateUserRequest save(CreateUserRequest createUserRequest) {
        CreateUserRequestDocument document = toDocument(createUserRequest);
        return toDomain(repository.save(document));
    }

    @Override
    public Optional<CreateUserRequest> findById(String id) {
        return repository.findById(id).map(this::toDomain);
    }

    @Override
    public List<CreateUserRequest> findAll() {
        return repository.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public boolean existsById(String id) {
        return repository.existsById(id);
    }

    @Override
    public void deleteById(String id) {
        repository.deleteById(id);
    }

    @Override
    public long count() {
        return repository.count();
    }

    private CreateUserRequestDocument toDocument(CreateUserRequest createUserRequest) {
        CreateUserRequestDocument document = new CreateUserRequestDocument();
        BeanUtils.copyProperties(createUserRequest, document);
        return document;
    }

    private CreateUserRequest toDomain(CreateUserRequestDocument document) {
        CreateUserRequest domain = new CreateUserRequest();
        BeanUtils.copyProperties(document, domain);
        return domain;
    }
}
