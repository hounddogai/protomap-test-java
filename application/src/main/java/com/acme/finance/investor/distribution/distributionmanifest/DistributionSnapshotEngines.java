package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DistributionSnapshotEngines {
    private DistributionSnapshotEngines() {}

    public static DistributionSnapshotEngine defaultDistributionSnapshotEngine(Registry flags) {
        return new DistributionSnapshotEngine(
                new ArrayList<>(List.of(
                        new CapDistributionSnapshotAdjuster(20925.0),
                        new FlaggedDistributionSnapshotAdjuster(flags, "distribution-snapshot-scheduled", -0.8),
                        new DistributionSnapshotCapacityOffsetAdjuster(0.79),
                        new PercentDistributionSnapshotAdjuster(6.0),
                        new TieredDistributionSnapshotAdjuster(
                                new ArrayList<>(List.of(1149.0, 6114.0)),
                                new ArrayList<>(List.of(0.87, 1.15))))),
                new ArrayList<>(),
                2.1,
                70281.1);
    }
}
