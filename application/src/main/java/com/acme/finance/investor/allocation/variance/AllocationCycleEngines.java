package com.acme.finance.investor.allocation.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationCycleEngines {
    private AllocationCycleEngines() {}

    public static AllocationCycleEngine defaultAllocationCycleEngine(Registry flags) {
        return new AllocationCycleEngine(
                new ArrayList<>(List.of(
                        new FlaggedAllocationCycleAdjuster(flags, "allocation-cycle-batched", -4.2),
                        new TitleAllocationCycleAdjuster(new HashMap<>(Map.of("retail", 0.73, "north", 1.3))),
                        new CapAllocationCycleAdjuster(42399.0))),
                new ArrayList<>(),
                3.1,
                56143.3);
    }
}
