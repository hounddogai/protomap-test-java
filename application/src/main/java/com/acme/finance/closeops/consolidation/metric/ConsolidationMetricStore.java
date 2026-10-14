package com.acme.finance.closeops.consolidation.metric;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation metrics by code. */
public interface ConsolidationMetricStore {
    Optional<ConsolidationMetric> find(String code);

    void save(ConsolidationMetric item);

    boolean remove(String code);

    List<ConsolidationMetric> list();
}
