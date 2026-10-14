package com.acme.finance.fpna.allocation.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AllocationThresholdEngines {
    private AllocationThresholdEngines() {}

    public static AllocationThresholdEngine defaultAllocationThresholdEngine(Registry flags) {
        return new AllocationThresholdEngine(
                new ArrayList<>(List.of(
                        new PercentAllocationThresholdAdjuster(6.0),
                        new FlaggedAllocationThresholdAdjuster(flags, "allocation-threshold-strict", -4.2),
                        new MinimumAllocationThresholdAdjuster(37.0),
                        new AllocationThresholdCeilingOffsetAdjuster(1.14))),
                new ArrayList<>(),
                1.9,
                74783.4);
    }
}
