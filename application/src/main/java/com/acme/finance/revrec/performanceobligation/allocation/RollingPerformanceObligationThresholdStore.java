package com.acme.finance.revrec.performanceobligation.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps rolling performance obligation thresholds by code. */
public interface RollingPerformanceObligationThresholdStore {
    Optional<RollingPerformanceObligationThreshold> find(String code);

    void save(RollingPerformanceObligationThreshold item);

    boolean remove(String code);

    List<RollingPerformanceObligationThreshold> list();
}
