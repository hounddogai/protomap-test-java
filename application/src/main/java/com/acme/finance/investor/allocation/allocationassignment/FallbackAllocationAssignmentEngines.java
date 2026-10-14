package com.acme.finance.investor.allocation.allocationassignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackAllocationAssignmentEngines {
    private FallbackAllocationAssignmentEngines() {}

    public static FallbackAllocationAssignmentEngine defaultFallbackAllocationAssignmentEngine(Registry flags) {
        return new FallbackAllocationAssignmentEngine(
                new ArrayList<>(List.of(
                        new TitleFallbackAllocationAssignmentAdjuster(new HashMap<>(Map.of("south", 0.97, "north", 1.25))),
                        new CapFallbackAllocationAssignmentAdjuster(17833.0),
                        new FlaggedFallbackAllocationAssignmentAdjuster(flags, "fallback-allocation-assignment-pending", -8.5),
                        new PercentFallbackAllocationAssignmentAdjuster(1.6))),
                new ArrayList<>(),
                2.2,
                51656.8);
    }
}
