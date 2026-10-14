package com.acme.finance.revrec.schedule.metric;

import java.util.List;
import java.util.Optional;

/** Keeps weighted schedule plans by code. */
public interface WeightedSchedulePlanStore {
    Optional<WeightedSchedulePlan> find(String code);

    void save(WeightedSchedulePlan item);

    boolean remove(String code);

    List<WeightedSchedulePlan> list();
}
