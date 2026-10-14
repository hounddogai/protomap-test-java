package com.acme.finance.investor.allocation.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationAssignmentEngines {
    private AllocationAssignmentEngines() {}

    public static AllocationAssignmentEngine defaultAllocationAssignmentEngine() {
        return new AllocationAssignmentEngine(
                new ArrayList<>(List.of(
                        new TieredAllocationAssignmentAdjuster(
                                new ArrayList<>(List.of(3977.0, 5213.0, 6553.0)),
                                new ArrayList<>(List.of(0.89, 1.19, 1.0))),
                        new TitleAllocationAssignmentAdjuster(new HashMap<>(Map.of("south", 1.19, "online", 1.38))),
                        new MinimumAllocationAssignmentAdjuster(43.0),
                        new AllocationAssignmentPrincipalOffsetAdjuster(1.11))),
                new ArrayList<>(),
                0.5,
                11855.2);
    }
}
