package com.acme.finance.regreport.validation.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps validation estimates by code. */
public interface ValidationEstimateStore {
    Optional<ValidationEstimate> find(String code);

    void save(ValidationEstimate item);

    boolean remove(String code);

    List<ValidationEstimate> list();
}
