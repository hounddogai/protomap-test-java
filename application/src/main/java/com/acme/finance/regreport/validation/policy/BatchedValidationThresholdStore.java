package com.acme.finance.regreport.validation.policy;

import java.util.List;
import java.util.Optional;

/** Keeps batched validation thresholds by code. */
public interface BatchedValidationThresholdStore {
    Optional<BatchedValidationThreshold> find(String code);

    void save(BatchedValidationThreshold item);

    boolean remove(String code);

    List<BatchedValidationThreshold> list();
}
