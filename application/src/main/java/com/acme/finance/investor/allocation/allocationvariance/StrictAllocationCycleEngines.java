package com.acme.finance.investor.allocation.allocationvariance;

import java.util.ArrayList;
import java.util.List;

public final class StrictAllocationCycleEngines {
    private StrictAllocationCycleEngines() {}

    public static StrictAllocationCycleEngine defaultStrictAllocationCycleEngine() {
        return new StrictAllocationCycleEngine(
                new ArrayList<>(List.of(
                        new CapStrictAllocationCycleAdjuster(24524.0),
                        new StrictAllocationCycleEndsAtOffsetAdjuster(0.96),
                        new PercentStrictAllocationCycleAdjuster(-24.5))),
                new ArrayList<>(),
                4.4,
                2053.1);
    }
}
