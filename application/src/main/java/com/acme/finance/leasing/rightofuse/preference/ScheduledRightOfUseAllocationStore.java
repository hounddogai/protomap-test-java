package com.acme.finance.leasing.rightofuse.preference;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled right of use allocations by code. */
public interface ScheduledRightOfUseAllocationStore {
    Optional<ScheduledRightOfUseAllocation> find(String code);

    void save(ScheduledRightOfUseAllocation item);

    boolean remove(String code);

    List<ScheduledRightOfUseAllocation> list();
}
