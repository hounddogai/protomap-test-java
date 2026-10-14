package com.acme.finance.revrec.performanceobligation.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps performance obligation milestones by code. */
public interface PerformanceObligationMilestoneStore {
    Optional<PerformanceObligationMilestone> find(String code);

    void save(PerformanceObligationMilestone item);

    boolean remove(String code);

    List<PerformanceObligationMilestone> list();
}
