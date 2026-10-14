package com.acme.finance.fpna.planversion.versionallocation;

import java.util.List;
import java.util.Optional;

/** Keeps regional plan version allocations by code. */
public interface RegionalPlanVersionAllocationStore {
    Optional<RegionalPlanVersionAllocation> find(String code);

    void save(RegionalPlanVersionAllocation item);

    boolean remove(String code);

    List<RegionalPlanVersionAllocation> list();
}
