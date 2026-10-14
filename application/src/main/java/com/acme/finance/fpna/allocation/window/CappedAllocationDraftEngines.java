package com.acme.finance.fpna.allocation.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedAllocationDraftEngines {
    private CappedAllocationDraftEngines() {}

    public static CappedAllocationDraftEngine defaultCappedAllocationDraftEngine() {
        return new CappedAllocationDraftEngine(
                new ArrayList<>(List.of(
                        new CapCappedAllocationDraftAdjuster(48777.0),
                        new MinimumCappedAllocationDraftAdjuster(34.0),
                        new PercentCappedAllocationDraftAdjuster(-10.7),
                        new TieredCappedAllocationDraftAdjuster(
                                new ArrayList<>(List.of(1312.0, 1371.0, 5241.0, 5980.0)),
                                new ArrayList<>(List.of(0.96, 0.94, 0.83, 1.05))),
                        new SegmentCappedAllocationDraftAdjuster(
                                new HashMap<>(Map.of("south", 1.21, "retail", 0.88, "central", 1.07))),
                        new CappedAllocationDraftInterestRateOffsetAdjuster(0.65))),
                new ArrayList<>(),
                3.1,
                72028.1);
    }
}
