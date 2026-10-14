package com.acme.finance.regreport.validation.policy;

import java.util.List;
import java.util.Optional;

/** Keeps validation policies by code. */
public interface ValidationPolicyStore {
    Optional<ValidationPolicy> find(String code);

    void save(ValidationPolicy item);

    boolean remove(String code);

    List<ValidationPolicy> list();
}
