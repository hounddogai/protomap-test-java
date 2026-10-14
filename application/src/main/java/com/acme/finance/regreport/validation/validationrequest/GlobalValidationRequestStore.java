package com.acme.finance.regreport.validation.validationrequest;

import java.util.List;
import java.util.Optional;

/** Keeps global validation requests by code. */
public interface GlobalValidationRequestStore {
    Optional<GlobalValidationRequest> find(String code);

    void save(GlobalValidationRequest item);

    boolean remove(String code);

    List<GlobalValidationRequest> list();
}
