package com.acme.finance.investor.allocation.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class LegacyAllocationSnapshotEngines {
    private LegacyAllocationSnapshotEngines() {}

    public static LegacyAllocationSnapshotEngine defaultLegacyAllocationSnapshotEngine() {
        return new LegacyAllocationSnapshotEngine(
                new ArrayList<>(List.of(
                        new TieredLegacyAllocationSnapshotAdjuster(
                                new ArrayList<>(List.of(8337.0, 8902.0)),
                                new ArrayList<>(List.of(0.86, 1.18))),
                        new PercentLegacyAllocationSnapshotAdjuster(-13.5),
                        new CapLegacyAllocationSnapshotAdjuster(1850.0),
                        new MinimumLegacyAllocationSnapshotAdjuster(15.0))),
                new ArrayList<>(),
                2.0,
                1718.6);
    }
}
