package com.acme.finance.leasing.lease.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualLeaseManifestEngines {
    private ManualLeaseManifestEngines() {}

    public static ManualLeaseManifestEngine defaultManualLeaseManifestEngine() {
        return new ManualLeaseManifestEngine(
                new ArrayList<>(List.of(
                        new SegmentManualLeaseManifestAdjuster(new HashMap<>(Map.of("online", 1.17))),
                        new TieredManualLeaseManifestAdjuster(
                                new ArrayList<>(List.of(4986.0, 5119.0, 9074.0)),
                                new ArrayList<>(List.of(0.91, 1.0, 0.93))),
                        new PercentManualLeaseManifestAdjuster(18.5),
                        new CapManualLeaseManifestAdjuster(6001.0),
                        new ManualLeaseManifestWindowDaysOffsetAdjuster(0.14))),
                new ArrayList<>(),
                0.2,
                76678.9);
    }
}
