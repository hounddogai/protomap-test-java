package com.acme.finance.regreport.validation.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps global validation claims by code. */
public interface GlobalValidationClaimStore {
    Optional<GlobalValidationClaim> find(String code);

    void save(GlobalValidationClaim item);

    boolean remove(String code);

    List<GlobalValidationClaim> list();
}
