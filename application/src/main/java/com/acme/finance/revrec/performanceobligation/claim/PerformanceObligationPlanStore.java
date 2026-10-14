package com.acme.finance.revrec.performanceobligation.claim;

import java.util.List;
import java.util.Optional;

/** Keeps performance obligation plans by code. */
public interface PerformanceObligationPlanStore {
    Optional<PerformanceObligationPlan> find(String code);

    void save(PerformanceObligationPlan item);

    boolean remove(String code);

    List<PerformanceObligationPlan> list();
}
