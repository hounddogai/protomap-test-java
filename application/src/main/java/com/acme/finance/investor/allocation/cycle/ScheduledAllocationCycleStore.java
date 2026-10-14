package com.acme.finance.investor.allocation.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled allocation cycles by code. */
public interface ScheduledAllocationCycleStore {
    Optional<ScheduledAllocationCycle> find(String code);

    void save(ScheduledAllocationCycle item);

    boolean remove(String code);

    List<ScheduledAllocationCycle> list();
}
