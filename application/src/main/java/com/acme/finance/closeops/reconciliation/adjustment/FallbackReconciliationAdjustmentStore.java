package com.acme.finance.closeops.reconciliation.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps fallback reconciliation adjustments by code. */
public interface FallbackReconciliationAdjustmentStore {
    Optional<FallbackReconciliationAdjustment> find(String code);

    void save(FallbackReconciliationAdjustment item);

    boolean remove(String code);

    List<FallbackReconciliationAdjustment> list();
}
