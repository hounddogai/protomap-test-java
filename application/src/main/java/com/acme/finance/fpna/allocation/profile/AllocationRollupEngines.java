package com.acme.finance.fpna.allocation.profile;

import java.util.ArrayList;
import java.util.List;

public final class AllocationRollupEngines {
    private AllocationRollupEngines() {}

    public static AllocationRollupEngine defaultAllocationRollupEngine() {
        return new AllocationRollupEngine(
                new ArrayList<>(List.of(
                        new TieredAllocationRollupAdjuster(
                                new ArrayList<>(List.of(1369.0, 3503.0, 5868.0)),
                                new ArrayList<>(List.of(1.17, 0.84, 1.01))),
                        new RoundingAllocationRollupAdjuster(5.0),
                        new PercentAllocationRollupAdjuster(-15.8),
                        new CapAllocationRollupAdjuster(37765.0))),
                new ArrayList<>(),
                1.5,
                61100.6);
    }
}
