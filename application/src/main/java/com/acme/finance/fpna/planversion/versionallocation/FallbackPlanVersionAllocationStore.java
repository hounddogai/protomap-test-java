package com.acme.finance.fpna.planversion.versionallocation;

import java.util.List;
import java.util.Optional;

/** Keeps fallback plan version allocations by code. */
public interface FallbackPlanVersionAllocationStore {
    Optional<FallbackPlanVersionAllocation> find(String code);

    void save(FallbackPlanVersionAllocation item);

    boolean remove(String code);

    List<FallbackPlanVersionAllocation> list();
}
