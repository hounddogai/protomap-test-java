package com.acme.finance.revrec.performanceobligation.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps batched performance obligation exceptions by code. */
public interface BatchedPerformanceObligationExceptionStore {
    Optional<BatchedPerformanceObligationException> find(String code);

    void save(BatchedPerformanceObligationException item);

    boolean remove(String code);

    List<BatchedPerformanceObligationException> list();
}
