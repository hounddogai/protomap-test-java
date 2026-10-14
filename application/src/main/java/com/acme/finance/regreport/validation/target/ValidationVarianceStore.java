package com.acme.finance.regreport.validation.target;

import java.util.List;
import java.util.Optional;

/** Keeps validation variances by code. */
public interface ValidationVarianceStore {
    Optional<ValidationVariance> find(String code);

    void save(ValidationVariance item);

    boolean remove(String code);

    List<ValidationVariance> list();
}
