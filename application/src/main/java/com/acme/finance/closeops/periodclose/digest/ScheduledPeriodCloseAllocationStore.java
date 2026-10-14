package com.acme.finance.closeops.periodclose.digest;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled period close allocations by code. */
public interface ScheduledPeriodCloseAllocationStore {
    Optional<ScheduledPeriodCloseAllocation> find(String code);

    void save(ScheduledPeriodCloseAllocation item);

    boolean remove(String code);

    List<ScheduledPeriodCloseAllocation> list();
}
