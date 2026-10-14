package com.acme.finance.closeops.periodclose.claim;

import java.util.List;
import java.util.Optional;

/** Keeps period close allocations by code. */
public interface PeriodCloseAllocationStore {
    Optional<PeriodCloseAllocation> find(String code);

    void save(PeriodCloseAllocation item);

    boolean remove(String code);

    List<PeriodCloseAllocation> list();
}
