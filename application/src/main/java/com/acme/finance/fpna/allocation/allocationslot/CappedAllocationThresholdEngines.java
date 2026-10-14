package com.acme.finance.fpna.allocation.allocationslot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CappedAllocationThresholdEngines {
    private CappedAllocationThresholdEngines() {}

    public static CappedAllocationThresholdEngine defaultCappedAllocationThresholdEngine(Registry flags) {
        return new CappedAllocationThresholdEngine(
                new ArrayList<>(List.of(
                        new CappedAllocationThresholdAttemptsOffsetAdjuster(0.03),
                        new MinimumCappedAllocationThresholdAdjuster(1.7),
                        new PercentCappedAllocationThresholdAdjuster(9.3),
                        new CapCappedAllocationThresholdAdjuster(23030.0),
                        new FlaggedCappedAllocationThresholdAdjuster(flags, "capped-allocation-threshold-primary", -7.3))),
                new ArrayList<>(),
                0.2,
                13009.0);
    }
}
