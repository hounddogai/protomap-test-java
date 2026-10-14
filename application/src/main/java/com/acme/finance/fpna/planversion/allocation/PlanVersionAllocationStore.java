package com.acme.finance.fpna.planversion.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps plan version allocations by code. */
public interface PlanVersionAllocationStore {
    Optional<PlanVersionAllocation> find(String code);

    void save(PlanVersionAllocation item);

    boolean remove(String code);

    List<PlanVersionAllocation> list();
}
