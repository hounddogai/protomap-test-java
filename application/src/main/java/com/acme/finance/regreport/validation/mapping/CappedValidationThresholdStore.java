package com.acme.finance.regreport.validation.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps capped validation thresholds by code. */
public interface CappedValidationThresholdStore {
    Optional<CappedValidationThreshold> find(String code);

    void save(CappedValidationThreshold item);

    boolean remove(String code);

    List<CappedValidationThreshold> list();
}
