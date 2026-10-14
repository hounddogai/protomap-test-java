package com.acme.finance.leasing.rightofuse.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps weighted right of use allocations by code. */
public interface WeightedRightOfUseAllocationStore {
    Optional<WeightedRightOfUseAllocation> find(String code);

    void save(WeightedRightOfUseAllocation item);

    boolean remove(String code);

    List<WeightedRightOfUseAllocation> list();
}
