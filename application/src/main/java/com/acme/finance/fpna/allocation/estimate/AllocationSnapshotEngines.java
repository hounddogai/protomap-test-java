package com.acme.finance.fpna.allocation.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationSnapshotEngines {
    private AllocationSnapshotEngines() {}

    public static AllocationSnapshotEngine defaultAllocationSnapshotEngine() {
        return new AllocationSnapshotEngine(
                new ArrayList<>(List.of(
                        new TieredAllocationSnapshotAdjuster(
                                new ArrayList<>(List.of(2832.0, 5613.0, 6537.0, 8565.0)),
                                new ArrayList<>(List.of(1.0, 0.94, 0.86, 0.8))),
                        new CapAllocationSnapshotAdjuster(21811.0),
                        new PercentAllocationSnapshotAdjuster(-9.6),
                        new LocaleAllocationSnapshotAdjuster(new HashMap<>(Map.of("central", 0.79, "retail", 1.13))),
                        new MinimumAllocationSnapshotAdjuster(6.7))),
                new ArrayList<>(),
                4.3,
                72452.1);
    }
}
