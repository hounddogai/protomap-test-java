package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AllocationSnapshotEngines {
    private AllocationSnapshotEngines() {}

    public static AllocationSnapshotEngine defaultAllocationSnapshotEngine(Registry flags) {
        return new AllocationSnapshotEngine(
                new ArrayList<>(List.of(
                        new FlaggedAllocationSnapshotAdjuster(flags, "allocation-snapshot-fallback", 5.7),
                        new AllocationSnapshotCeilingOffsetAdjuster(0.79),
                        new TieredAllocationSnapshotAdjuster(
                                new ArrayList<>(List.of(634.0, 5434.0)),
                                new ArrayList<>(List.of(0.99, 1.1))))),
                new ArrayList<>(),
                4.2,
                17136.3);
    }
}
