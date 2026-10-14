package com.acme.finance.taxops.taxreturn.group;

import java.util.List;
import java.util.Optional;

/** Keeps tax return adjustments by code. */
public interface TaxReturnAdjustmentStore {
    Optional<TaxReturnAdjustment> find(String code);

    void save(TaxReturnAdjustment item);

    boolean remove(String code);

    List<TaxReturnAdjustment> list();
}
