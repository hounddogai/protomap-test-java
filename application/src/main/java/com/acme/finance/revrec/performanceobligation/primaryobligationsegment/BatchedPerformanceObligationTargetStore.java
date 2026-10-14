package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.List;
import java.util.Optional;

/** Keeps batched performance obligation targets by code. */
public interface BatchedPerformanceObligationTargetStore {
    Optional<BatchedPerformanceObligationTarget> find(String code);

    void save(BatchedPerformanceObligationTarget item);

    boolean remove(String code);

    List<BatchedPerformanceObligationTarget> list();
}
