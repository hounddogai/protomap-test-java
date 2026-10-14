package com.acme.finance.regreport.validation.validationrequest;

import java.util.List;
import java.util.Optional;

/** Keeps regional validation variances by code. */
public interface RegionalValidationVarianceStore {
    Optional<RegionalValidationVariance> find(String code);

    void save(RegionalValidationVariance item);

    boolean remove(String code);

    List<RegionalValidationVariance> list();
}
