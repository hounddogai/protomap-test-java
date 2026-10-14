package com.acme.finance.closeops.reconciliation.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation cycles by code. */
public interface ReconciliationCycleStore {
    Optional<ReconciliationCycle> find(String code);

    void save(ReconciliationCycle item);

    boolean remove(String code);

    List<ReconciliationCycle> list();
}
