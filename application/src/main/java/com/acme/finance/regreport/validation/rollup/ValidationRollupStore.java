package com.acme.finance.regreport.validation.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps validation rollups by code. */
public interface ValidationRollupStore {
    Optional<ValidationRollup> find(String code);

    void save(ValidationRollup item);

    boolean remove(String code);

    List<ValidationRollup> list();
}
