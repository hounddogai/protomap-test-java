package com.acme.finance.regreport.validation.request;

import java.util.List;
import java.util.Optional;

/** Keeps validation requests by code. */
public interface ValidationRequestStore {
    Optional<ValidationRequest> find(String code);

    void save(ValidationRequest item);

    boolean remove(String code);

    List<ValidationRequest> list();
}
