package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps strict performance obligation plans by code. */
public interface StrictPerformanceObligationPlanStore {
    Optional<StrictPerformanceObligationPlan> find(String code);

    void save(StrictPerformanceObligationPlan item);

    boolean remove(String code);

    List<StrictPerformanceObligationPlan> list();
}
