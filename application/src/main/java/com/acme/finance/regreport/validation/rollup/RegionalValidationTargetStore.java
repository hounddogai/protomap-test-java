package com.acme.finance.regreport.validation.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps regional validation targets by code. */
public interface RegionalValidationTargetStore {
    Optional<RegionalValidationTarget> find(String code);

    void save(RegionalValidationTarget item);

    boolean remove(String code);

    List<RegionalValidationTarget> list();
}
