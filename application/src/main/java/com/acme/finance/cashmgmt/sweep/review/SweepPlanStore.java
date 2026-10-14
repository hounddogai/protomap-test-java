package com.acme.finance.cashmgmt.sweep.review;

import java.util.List;
import java.util.Optional;

/** Keeps sweep plans by code. */
public interface SweepPlanStore {
    Optional<SweepPlan> find(String code);

    void save(SweepPlan item);

    boolean remove(String code);

    List<SweepPlan> list();
}
