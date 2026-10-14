package com.acme.finance.revrec.schedule.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps schedule allocations by code. */
public interface ScheduleAllocationStore {
    Optional<ScheduleAllocation> find(String code);

    void save(ScheduleAllocation item);

    boolean remove(String code);

    List<ScheduleAllocation> list();
}
