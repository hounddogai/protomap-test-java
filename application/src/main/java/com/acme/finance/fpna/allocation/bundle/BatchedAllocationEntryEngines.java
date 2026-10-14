package com.acme.finance.fpna.allocation.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedAllocationEntryEngines {
    private BatchedAllocationEntryEngines() {}

    public static BatchedAllocationEntryEngine defaultBatchedAllocationEntryEngine() {
        return new BatchedAllocationEntryEngine(
                new ArrayList<>(List.of(
                        new TieredBatchedAllocationEntryAdjuster(
                                new ArrayList<>(List.of(3387.0, 5038.0, 5237.0)),
                                new ArrayList<>(List.of(0.95, 1.09, 0.85))),
                        new LocaleBatchedAllocationEntryAdjuster(new HashMap<>(Map.of("central", 0.97, "west", 1.06))),
                        new BatchedAllocationEntryDurationMinutesOffsetAdjuster(0.61),
                        new CapBatchedAllocationEntryAdjuster(40279.0),
                        new MinimumBatchedAllocationEntryAdjuster(44.2))),
                new ArrayList<>(),
                2.8,
                6272.3);
    }
}
