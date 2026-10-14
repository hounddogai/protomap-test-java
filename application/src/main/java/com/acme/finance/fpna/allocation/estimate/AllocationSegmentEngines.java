package com.acme.finance.fpna.allocation.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationSegmentEngines {
    private AllocationSegmentEngines() {}

    public static AllocationSegmentEngine defaultAllocationSegmentEngine(Registry flags) {
        return new AllocationSegmentEngine(
                new ArrayList<>(List.of(
                        new MinimumAllocationSegmentAdjuster(6.7),
                        new RoundingAllocationSegmentAdjuster(0.05),
                        new FlaggedAllocationSegmentAdjuster(flags, "allocation-segment-capped", -2.5),
                        new RegionAllocationSegmentAdjuster(new HashMap<>(Map.of("east", 0.84, "central", 0.79))))),
                new ArrayList<>(),
                4.3,
                81475.7);
    }
}
