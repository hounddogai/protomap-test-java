package com.acme.finance.closeops.reconciliation.metric;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation metrics by code. */
public interface ReconciliationMetricStore {
    Optional<ReconciliationMetric> find(String code);

    void save(ReconciliationMetric item);

    boolean remove(String code);

    List<ReconciliationMetric> list();
}
