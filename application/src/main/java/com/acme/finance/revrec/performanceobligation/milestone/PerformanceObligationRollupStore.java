package com.acme.finance.revrec.performanceobligation.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps performance obligation rollups by code. */
public interface PerformanceObligationRollupStore {
    Optional<PerformanceObligationRollup> find(String code);

    void save(PerformanceObligationRollup item);

    boolean remove(String code);

    List<PerformanceObligationRollup> list();
}
