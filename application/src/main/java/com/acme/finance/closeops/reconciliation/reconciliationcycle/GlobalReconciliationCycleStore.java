package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import java.util.List;
import java.util.Optional;

/** Keeps global reconciliation cycles by code. */
public interface GlobalReconciliationCycleStore {
    Optional<GlobalReconciliationCycle> find(String code);

    void save(GlobalReconciliationCycle item);

    boolean remove(String code);

    List<GlobalReconciliationCycle> list();
}
