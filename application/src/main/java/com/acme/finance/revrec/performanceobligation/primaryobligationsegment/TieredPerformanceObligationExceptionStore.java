package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.List;
import java.util.Optional;

/** Keeps tiered performance obligation exceptions by code. */
public interface TieredPerformanceObligationExceptionStore {
    Optional<TieredPerformanceObligationException> find(String code);

    void save(TieredPerformanceObligationException item);

    boolean remove(String code);

    List<TieredPerformanceObligationException> list();
}
