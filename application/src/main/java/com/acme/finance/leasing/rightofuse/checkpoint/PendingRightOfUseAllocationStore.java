package com.acme.finance.leasing.rightofuse.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps pending right of use allocations by code. */
public interface PendingRightOfUseAllocationStore {
    Optional<PendingRightOfUseAllocation> find(String code);

    void save(PendingRightOfUseAllocation item);

    boolean remove(String code);

    List<PendingRightOfUseAllocation> list();
}
