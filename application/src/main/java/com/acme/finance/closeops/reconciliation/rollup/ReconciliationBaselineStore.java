package com.acme.finance.closeops.reconciliation.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation baselines by code. */
public interface ReconciliationBaselineStore {
    Optional<ReconciliationBaseline> find(String code);

    void save(ReconciliationBaseline item);

    boolean remove(String code);

    List<ReconciliationBaseline> list();
}
