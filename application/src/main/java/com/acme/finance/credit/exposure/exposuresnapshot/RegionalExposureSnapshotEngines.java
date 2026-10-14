package com.acme.finance.credit.exposure.exposuresnapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalExposureSnapshotEngines {
    private RegionalExposureSnapshotEngines() {}

    public static RegionalExposureSnapshotEngine defaultRegionalExposureSnapshotEngine(Registry flags) {
        return new RegionalExposureSnapshotEngine(
                new ArrayList<>(List.of(
                        new FlaggedRegionalExposureSnapshotAdjuster(flags, "regional-exposure-snapshot-weighted", 0.1),
                        new PercentRegionalExposureSnapshotAdjuster(-18.3),
                        new LabelRegionalExposureSnapshotAdjuster(new HashMap<>(Map.of("online", 1.3, "retail", 1.29))))),
                new ArrayList<>(),
                3.5,
                66495.0);
    }
}
