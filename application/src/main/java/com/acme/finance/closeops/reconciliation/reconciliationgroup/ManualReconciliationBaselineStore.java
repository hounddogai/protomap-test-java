package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import java.util.List;
import java.util.Optional;

/** Keeps manual reconciliation baselines by code. */
public interface ManualReconciliationBaselineStore {
    Optional<ManualReconciliationBaseline> find(String code);

    void save(ManualReconciliationBaseline item);

    boolean remove(String code);

    List<ManualReconciliationBaseline> list();
}
