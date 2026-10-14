package com.acme.finance.revrec.performanceobligation.metric;

import java.util.List;
import java.util.Optional;

/** Keeps batched performance obligation cycles by code. */
public interface BatchedPerformanceObligationCycleStore {
    Optional<BatchedPerformanceObligationCycle> find(String code);

    void save(BatchedPerformanceObligationCycle item);

    boolean remove(String code);

    List<BatchedPerformanceObligationCycle> list();
}
