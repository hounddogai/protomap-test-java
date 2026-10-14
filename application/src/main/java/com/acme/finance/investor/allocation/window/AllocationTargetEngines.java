package com.acme.finance.investor.allocation.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AllocationTargetEngines {
    private AllocationTargetEngines() {}

    public static AllocationTargetEngine defaultAllocationTargetEngine(Registry flags) {
        return new AllocationTargetEngine(
                new ArrayList<>(List.of(
                        new CapAllocationTargetAdjuster(2256.0),
                        new PercentAllocationTargetAdjuster(5.7),
                        new FlaggedAllocationTargetAdjuster(flags, "allocation-target-scheduled", -0.6),
                        new RoundingAllocationTargetAdjuster(5.0))),
                new ArrayList<>(),
                4.0,
                22795.2);
    }
}
