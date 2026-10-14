package com.acme.finance.revrec.performanceobligation.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled performance obligation adjustments by code. */
public interface ScheduledPerformanceObligationAdjustmentStore {
    Optional<ScheduledPerformanceObligationAdjustment> find(String code);

    void save(ScheduledPerformanceObligationAdjustment item);

    boolean remove(String code);

    List<ScheduledPerformanceObligationAdjustment> list();
}
