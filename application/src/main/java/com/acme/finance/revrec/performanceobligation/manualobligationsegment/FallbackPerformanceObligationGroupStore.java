package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.List;
import java.util.Optional;

/** Keeps fallback performance obligation groups by code. */
public interface FallbackPerformanceObligationGroupStore {
    Optional<FallbackPerformanceObligationGroup> find(String code);

    void save(FallbackPerformanceObligationGroup item);

    boolean remove(String code);

    List<FallbackPerformanceObligationGroup> list();
}
