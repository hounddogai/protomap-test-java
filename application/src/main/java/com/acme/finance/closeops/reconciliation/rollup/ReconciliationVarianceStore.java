package com.acme.finance.closeops.reconciliation.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation variances by code. */
public interface ReconciliationVarianceStore {
    Optional<ReconciliationVariance> find(String code);

    void save(ReconciliationVariance item);

    boolean remove(String code);

    List<ReconciliationVariance> list();
}
