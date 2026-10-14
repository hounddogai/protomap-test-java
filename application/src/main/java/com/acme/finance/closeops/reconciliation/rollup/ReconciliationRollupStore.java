package com.acme.finance.closeops.reconciliation.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation rollups by code. */
public interface ReconciliationRollupStore {
    Optional<ReconciliationRollup> find(String code);

    void save(ReconciliationRollup item);

    boolean remove(String code);

    List<ReconciliationRollup> list();
}
