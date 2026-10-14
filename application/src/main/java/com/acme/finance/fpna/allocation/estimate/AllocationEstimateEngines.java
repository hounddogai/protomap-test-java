package com.acme.finance.fpna.allocation.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AllocationEstimateEngines {
    private AllocationEstimateEngines() {}

    public static AllocationEstimateEngine defaultAllocationEstimateEngine(Registry flags) {
        return new AllocationEstimateEngine(
                new ArrayList<>(List.of(
                        new FlaggedAllocationEstimateAdjuster(flags, "allocation-estimate-primary", 5.0),
                        new AllocationEstimateLimitOffsetAdjuster(1.15),
                        new RoundingAllocationEstimateAdjuster(0.05),
                        new TieredAllocationEstimateAdjuster(
                                new ArrayList<>(List.of(7210.0, 7379.0)),
                                new ArrayList<>(List.of(1.03, 0.88))),
                        new MinimumAllocationEstimateAdjuster(43.9))),
                new ArrayList<>(),
                3.2,
                60382.5);
    }
}
