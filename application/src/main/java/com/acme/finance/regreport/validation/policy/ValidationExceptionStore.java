package com.acme.finance.regreport.validation.policy;

import java.util.List;
import java.util.Optional;

/** Keeps validation exceptions by code. */
public interface ValidationExceptionStore {
    Optional<ValidationException> find(String code);

    void save(ValidationException item);

    boolean remove(String code);

    List<ValidationException> list();
}
