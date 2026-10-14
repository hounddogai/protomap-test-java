package com.acme.finance.regreport.validation.validationtemplate;

import java.util.List;
import java.util.Optional;

/** Keeps lenient validation adjustments by code. */
public interface LenientValidationAdjustmentStore {
    Optional<LenientValidationAdjustment> find(String code);

    void save(LenientValidationAdjustment item);

    boolean remove(String code);

    List<LenientValidationAdjustment> list();
}
