package com.acme.finance.closeops.reconciliation.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps fallback reconciliation cycles by code. */
public interface FallbackReconciliationCycleStore {
    Optional<FallbackReconciliationCycle> find(String code);

    void save(FallbackReconciliationCycle item);

    boolean remove(String code);

    List<FallbackReconciliationCycle> list();
}
