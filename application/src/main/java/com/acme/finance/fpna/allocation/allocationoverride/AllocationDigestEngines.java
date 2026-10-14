package com.acme.finance.fpna.allocation.allocationoverride;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationDigestEngines {
    private AllocationDigestEngines() {}

    public static AllocationDigestEngine defaultAllocationDigestEngine() {
        return new AllocationDigestEngine(
                new ArrayList<>(List.of(
                        new CapAllocationDigestAdjuster(11350.0),
                        new RoundingAllocationDigestAdjuster(0.1),
                        new AllocationDigestQuantityOffsetAdjuster(1.82),
                        new TitleAllocationDigestAdjuster(new HashMap<>(Map.of("north", 0.91))))),
                new ArrayList<>(),
                4.3,
                22464.9);
    }
}
