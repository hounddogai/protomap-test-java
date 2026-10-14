package com.acme.finance.credit.exposure.snapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ExposureSnapshotEngines {
    private ExposureSnapshotEngines() {}

    public static ExposureSnapshotEngine defaultExposureSnapshotEngine(Registry flags) {
        return new ExposureSnapshotEngine(
                new ArrayList<>(List.of(
                        new FlaggedExposureSnapshotAdjuster(flags, "exposure-snapshot-fallback", 1.4),
                        new RoundingExposureSnapshotAdjuster(0.05),
                        new MinimumExposureSnapshotAdjuster(18.3),
                        new ExposureSnapshotFloorValueOffsetAdjuster(1.5),
                        new PercentExposureSnapshotAdjuster(-4.9))),
                new ArrayList<>(),
                2.1,
                95388.1);
    }
}
