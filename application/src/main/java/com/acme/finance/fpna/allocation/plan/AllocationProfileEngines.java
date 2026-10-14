package com.acme.finance.fpna.allocation.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationProfileEngines {
    private AllocationProfileEngines() {}

    public static AllocationProfileEngine defaultAllocationProfileEngine() {
        return new AllocationProfileEngine(
                new ArrayList<>(List.of(
                        new PercentAllocationProfileAdjuster(2.2),
                        new TieredAllocationProfileAdjuster(
                                new ArrayList<>(List.of(123.0, 1756.0, 3635.0)),
                                new ArrayList<>(List.of(0.84, 0.98, 0.99))),
                        new UnitAllocationProfileAdjuster(new HashMap<>(Map.of("south", 0.93, "north", 1.08, "retail", 1.29))),
                        new MinimumAllocationProfileAdjuster(36.3),
                        new CapAllocationProfileAdjuster(21206.0),
                        new RoundingAllocationProfileAdjuster(0.05))),
                new ArrayList<>(),
                1.4,
                99855.6);
    }
}
