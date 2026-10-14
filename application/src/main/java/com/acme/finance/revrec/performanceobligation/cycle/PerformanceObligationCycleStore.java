package com.acme.finance.revrec.performanceobligation.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps performance obligation cycles by code. */
public interface PerformanceObligationCycleStore {
    Optional<PerformanceObligationCycle> find(String code);

    void save(PerformanceObligationCycle item);

    boolean remove(String code);

    List<PerformanceObligationCycle> list();
}
