package com.acme.finance.revrec.performanceobligation.metric;

import java.util.List;
import java.util.Optional;

/** Keeps performance obligation metrics by code. */
public interface PerformanceObligationMetricStore {
    Optional<PerformanceObligationMetric> find(String code);

    void save(PerformanceObligationMetric item);

    boolean remove(String code);

    List<PerformanceObligationMetric> list();
}
