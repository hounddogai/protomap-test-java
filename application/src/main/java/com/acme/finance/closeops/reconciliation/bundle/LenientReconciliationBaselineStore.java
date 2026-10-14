package com.acme.finance.closeops.reconciliation.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps lenient reconciliation baselines by code. */
public interface LenientReconciliationBaselineStore {
    Optional<LenientReconciliationBaseline> find(String code);

    void save(LenientReconciliationBaseline item);

    boolean remove(String code);

    List<LenientReconciliationBaseline> list();
}
