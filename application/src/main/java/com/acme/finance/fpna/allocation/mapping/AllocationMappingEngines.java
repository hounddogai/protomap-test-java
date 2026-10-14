package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AllocationMappingEngines {
    private AllocationMappingEngines() {}

    public static AllocationMappingEngine defaultAllocationMappingEngine(Registry flags) {
        return new AllocationMappingEngine(
                new ArrayList<>(List.of(
                        new FlaggedAllocationMappingAdjuster(flags, "allocation-mapping-primary", -1.1),
                        new AllocationMappingBudgetOffsetAdjuster(0.2),
                        new MinimumAllocationMappingAdjuster(24.4))),
                new ArrayList<>(),
                1.9,
                29192.6);
    }
}
