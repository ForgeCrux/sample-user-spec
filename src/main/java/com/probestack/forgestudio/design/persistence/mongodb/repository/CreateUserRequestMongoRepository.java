package com.probestack.forgestudio.design.persistence.mongodb.repository;

import com.probestack.forgestudio.design.persistence.mongodb.document.CreateUserRequestDocument;
import java.lang.String;
import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * Spring Data MongoDB repository for CreateUserRequest documents.
 */
public interface CreateUserRequestMongoRepository extends MongoRepository<CreateUserRequestDocument, String> {
}
