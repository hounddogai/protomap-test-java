package com.acme.finance.revrec.performanceobligation.window;

import java.util.List;
import java.util.Optional;

/** Keeps performance obligation thresholds by code. */
public interface PerformanceObligationThresholdStore {
    Optional<PerformanceObligationThreshold> find(String code);

    void save(PerformanceObligationThreshold item);

    boolean remove(String code);

    List<PerformanceObligationThreshold> list();
}
