package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.List;
import java.util.Optional;

/** Keeps fallback performance obligation cycles by code. */
public interface FallbackPerformanceObligationCycleStore {
    Optional<FallbackPerformanceObligationCycle> find(String code);

    void save(FallbackPerformanceObligationCycle item);

    boolean remove(String code);

    List<FallbackPerformanceObligationCycle> list();
}
