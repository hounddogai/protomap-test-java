package com.acme.finance.closeops.periodclose.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps weighted period close allocations by code. */
public interface WeightedPeriodCloseAllocationStore {
    Optional<WeightedPeriodCloseAllocation> find(String code);

    void save(WeightedPeriodCloseAllocation item);

    boolean remove(String code);

    List<WeightedPeriodCloseAllocation> list();
}
