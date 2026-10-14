package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CappedAllocationSnapshotEngines {
    private CappedAllocationSnapshotEngines() {}

    public static CappedAllocationSnapshotEngine defaultCappedAllocationSnapshotEngine(Registry flags) {
        return new CappedAllocationSnapshotEngine(
                new ArrayList<>(List.of(
                        new RoundingCappedAllocationSnapshotAdjuster(0.05),
                        new FlaggedCappedAllocationSnapshotAdjuster(flags, "capped-allocation-snapshot-capped", -9.4),
                        new PercentCappedAllocationSnapshotAdjuster(-20.1),
                        new MinimumCappedAllocationSnapshotAdjuster(17.3),
                        new CapCappedAllocationSnapshotAdjuster(20935.0),
                        new TieredCappedAllocationSnapshotAdjuster(
                                new ArrayList<>(List.of(2769.0, 7450.0)),
                                new ArrayList<>(List.of(1.02, 1.12))))),
                new ArrayList<>(),
                3.3,
                36705.9);
    }
}
