package com.acme.finance.credit.exposure.exposuresnapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledExposureSnapshotEngines {
    private ScheduledExposureSnapshotEngines() {}

    public static ScheduledExposureSnapshotEngine defaultScheduledExposureSnapshotEngine(Registry flags) {
        return new ScheduledExposureSnapshotEngine(
                new ArrayList<>(List.of(
                        new TieredScheduledExposureSnapshotAdjuster(
                                new ArrayList<>(List.of(5571.0, 9682.0)),
                                new ArrayList<>(List.of(1.2, 0.99))),
                        new CapScheduledExposureSnapshotAdjuster(36998.0),
                        new MinimumScheduledExposureSnapshotAdjuster(45.3),
                        new RoundingScheduledExposureSnapshotAdjuster(5.0),
                        new FlaggedScheduledExposureSnapshotAdjuster(flags, "scheduled-exposure-snapshot-manual", -5.8))),
                new ArrayList<>(),
                2.1,
                42300.1);
    }
}
