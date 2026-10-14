package com.acme.finance.revrec.schedule.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps schedule plans by code. */
public interface SchedulePlanStore {
    Optional<SchedulePlan> find(String code);

    void save(SchedulePlan item);

    boolean remove(String code);

    List<SchedulePlan> list();
}
