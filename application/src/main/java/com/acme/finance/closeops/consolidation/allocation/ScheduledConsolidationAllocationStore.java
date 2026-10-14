package com.acme.finance.closeops.consolidation.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled consolidation allocations by code. */
public interface ScheduledConsolidationAllocationStore {
    Optional<ScheduledConsolidationAllocation> find(String code);

    void save(ScheduledConsolidationAllocation item);

    boolean remove(String code);

    List<ScheduledConsolidationAllocation> list();
}
