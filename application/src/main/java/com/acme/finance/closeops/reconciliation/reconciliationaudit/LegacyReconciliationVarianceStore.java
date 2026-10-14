package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.List;
import java.util.Optional;

/** Keeps legacy reconciliation variances by code. */
public interface LegacyReconciliationVarianceStore {
    Optional<LegacyReconciliationVariance> find(String code);

    void save(LegacyReconciliationVariance item);

    boolean remove(String code);

    List<LegacyReconciliationVariance> list();
}
