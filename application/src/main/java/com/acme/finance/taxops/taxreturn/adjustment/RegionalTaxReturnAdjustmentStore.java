package com.acme.finance.taxops.taxreturn.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps regional tax return adjustments by code. */
public interface RegionalTaxReturnAdjustmentStore {
    Optional<RegionalTaxReturnAdjustment> find(String code);

    void save(RegionalTaxReturnAdjustment item);

    boolean remove(String code);

    List<RegionalTaxReturnAdjustment> list();
}
