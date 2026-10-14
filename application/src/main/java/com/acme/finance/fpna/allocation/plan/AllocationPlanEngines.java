package com.acme.finance.fpna.allocation.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationPlanEngines {
    private AllocationPlanEngines() {}

    public static AllocationPlanEngine defaultAllocationPlanEngine() {
        return new AllocationPlanEngine(
                new ArrayList<>(List.of(
                        new CapAllocationPlanAdjuster(46694.0),
                        new AllocationPlanDurationMinutesOffsetAdjuster(0.27),
                        new RoundingAllocationPlanAdjuster(0.05),
                        new TieredAllocationPlanAdjuster(
                                new ArrayList<>(List.of(4012.0, 8026.0, 9196.0)),
                                new ArrayList<>(List.of(0.83, 1.14, 1.03))),
                        new MinimumAllocationPlanAdjuster(2.3),
                        new LabelAllocationPlanAdjuster(new HashMap<>(Map.of("south", 1.0, "north", 1.32, "online", 1.06))))),
                new ArrayList<>(),
                0.6,
                92855.4);
    }
}
