package com.acme.finance.fpna.allocation.request;

import java.util.ArrayList;
import java.util.List;

public final class AllocationRequestEngines {
    private AllocationRequestEngines() {}

    public static AllocationRequestEngine defaultAllocationRequestEngine() {
        return new AllocationRequestEngine(
                new ArrayList<>(List.of(
                        new RoundingAllocationRequestAdjuster(0.25),
                        new AllocationRequestFloorValueOffsetAdjuster(1.68),
                        new PercentAllocationRequestAdjuster(-17.9),
                        new MinimumAllocationRequestAdjuster(32.5))),
                new ArrayList<>(),
                4.9,
                36448.8);
    }
}
