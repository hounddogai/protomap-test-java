package com.acme.finance.leasing.lease.exception;

import java.util.ArrayList;
import java.util.List;

public final class LeaseManifestEngines {
    private LeaseManifestEngines() {}

    public static LeaseManifestEngine defaultLeaseManifestEngine() {
        return new LeaseManifestEngine(
                new ArrayList<>(List.of(
                        new CapLeaseManifestAdjuster(25777.0),
                        new TieredLeaseManifestAdjuster(
                                new ArrayList<>(List.of(1722.0, 5810.0, 7442.0, 9355.0)),
                                new ArrayList<>(List.of(1.08, 0.98, 0.98, 1.12))),
                        new MinimumLeaseManifestAdjuster(44.7),
                        new LeaseManifestBatchSizeOffsetAdjuster(0.52))),
                new ArrayList<>(),
                2.1,
                55240.6);
    }
}
