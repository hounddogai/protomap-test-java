package com.acme.finance.fpna.allocation.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationAssignmentEngines {
    private AllocationAssignmentEngines() {}

    public static AllocationAssignmentEngine defaultAllocationAssignmentEngine() {
        return new AllocationAssignmentEngine(
                new ArrayList<>(List.of(
                        new RoundingAllocationAssignmentAdjuster(0.05),
                        new TieredAllocationAssignmentAdjuster(
                                new ArrayList<>(List.of(237.0, 3399.0, 5181.0, 8336.0)),
                                new ArrayList<>(List.of(0.99, 1.2, 1.09, 0.95))),
                        new LabelAllocationAssignmentAdjuster(new HashMap<>(Map.of("east", 1.18, "online", 1.06))))),
                new ArrayList<>(),
                3.0,
                98871.2);
    }
}
