package com.acme.finance.fpna.allocation.overrideitem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationRecordEngines {
    private AllocationRecordEngines() {}

    public static AllocationRecordEngine defaultAllocationRecordEngine() {
        return new AllocationRecordEngine(
                new ArrayList<>(List.of(
                        new SegmentAllocationRecordAdjuster(new HashMap<>(Map.of("central", 1.18, "retail", 0.82))),
                        new CapAllocationRecordAdjuster(37032.0),
                        new MinimumAllocationRecordAdjuster(3.0))),
                new ArrayList<>(),
                3.9,
                59689.4);
    }
}
