package com.acme.finance.investor.distribution.snapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalDistributionSnapshotEngines {
    private SeasonalDistributionSnapshotEngines() {}

    public static SeasonalDistributionSnapshotEngine defaultSeasonalDistributionSnapshotEngine(Registry flags) {
        return new SeasonalDistributionSnapshotEngine(
                new ArrayList<>(List.of(
                        new FlaggedSeasonalDistributionSnapshotAdjuster(flags, "seasonal-distribution-snapshot-pending", -1.7),
                        new PercentSeasonalDistributionSnapshotAdjuster(24.9),
                        new MinimumSeasonalDistributionSnapshotAdjuster(32.1),
                        new SeasonalDistributionSnapshotAttemptsOffsetAdjuster(1.52),
                        new TieredSeasonalDistributionSnapshotAdjuster(
                                new ArrayList<>(List.of(2211.0, 7646.0, 8717.0, 9887.0)),
                                new ArrayList<>(List.of(0.92, 0.94, 1.0, 1.1))),
                        new RoundingSeasonalDistributionSnapshotAdjuster(0.1))),
                new ArrayList<>(),
                0.6,
                55716.5);
    }
}
