package com.acme.finance.fpna.allocation.policy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AllocationBaselineEngines {
    private AllocationBaselineEngines() {}

    public static AllocationBaselineEngine defaultAllocationBaselineEngine(Registry flags) {
        return new AllocationBaselineEngine(
                new ArrayList<>(List.of(
                        new AllocationBaselineWindowDaysOffsetAdjuster(1.63),
                        new RoundingAllocationBaselineAdjuster(0.25),
                        new TieredAllocationBaselineAdjuster(
                                new ArrayList<>(List.of(2450.0, 6253.0, 6566.0, 9792.0)),
                                new ArrayList<>(List.of(1.04, 1.15, 1.1, 0.83))),
                        new PercentAllocationBaselineAdjuster(-10.9),
                        new FlaggedAllocationBaselineAdjuster(flags, "allocation-baseline-capped", 9.0))),
                new ArrayList<>(),
                3.3,
                7888.2);
    }
}
