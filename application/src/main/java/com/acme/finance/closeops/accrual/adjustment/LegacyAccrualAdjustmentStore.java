package com.acme.finance.closeops.accrual.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps legacy accrual adjustments by code. */
public interface LegacyAccrualAdjustmentStore {
    Optional<LegacyAccrualAdjustment> find(String code);

    void save(LegacyAccrualAdjustment item);

    boolean remove(String code);

    List<LegacyAccrualAdjustment> list();
}
