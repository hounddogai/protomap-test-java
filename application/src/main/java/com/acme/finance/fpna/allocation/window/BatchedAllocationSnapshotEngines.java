package com.acme.finance.fpna.allocation.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedAllocationSnapshotEngines {
    private BatchedAllocationSnapshotEngines() {}

    public static BatchedAllocationSnapshotEngine defaultBatchedAllocationSnapshotEngine() {
        return new BatchedAllocationSnapshotEngine(
                new ArrayList<>(List.of(
                        new TieredBatchedAllocationSnapshotAdjuster(
                                new ArrayList<>(List.of(4428.0, 4519.0, 5041.0, 6513.0)),
                                new ArrayList<>(List.of(1.08, 0.9, 1.01, 0.87))),
                        new BatchedAllocationSnapshotCapacityOffsetAdjuster(0.58),
                        new TitleBatchedAllocationSnapshotAdjuster(new HashMap<>(Map.of("central", 1.2, "west", 1.26))),
                        new MinimumBatchedAllocationSnapshotAdjuster(6.0))),
                new ArrayList<>(),
                4.0,
                70804.8);
    }
}
