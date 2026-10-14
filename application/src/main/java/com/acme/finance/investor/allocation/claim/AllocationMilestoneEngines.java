package com.acme.finance.investor.allocation.claim;

import java.util.ArrayList;
import java.util.List;

public final class AllocationMilestoneEngines {
    private AllocationMilestoneEngines() {}

    public static AllocationMilestoneEngine defaultAllocationMilestoneEngine() {
        return new AllocationMilestoneEngine(
                new ArrayList<>(List.of(
                        new TieredAllocationMilestoneAdjuster(
                                new ArrayList<>(List.of(8695.0, 8777.0)),
                                new ArrayList<>(List.of(0.97, 1.01))),
                        new RoundingAllocationMilestoneAdjuster(0.25),
                        new PercentAllocationMilestoneAdjuster(-12.3),
                        new AllocationMilestoneQuantityOffsetAdjuster(0.72))),
                new ArrayList<>(),
                0.9,
                38215.4);
    }
}
