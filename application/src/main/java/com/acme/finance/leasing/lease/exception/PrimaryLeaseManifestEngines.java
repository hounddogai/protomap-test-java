package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryLeaseManifestEngines {
    private PrimaryLeaseManifestEngines() {}

    public static PrimaryLeaseManifestEngine defaultPrimaryLeaseManifestEngine(Registry flags) {
        return new PrimaryLeaseManifestEngine(
                new ArrayList<>(List.of(
                        new PrimaryLeaseManifestRetriesOffsetAdjuster(0.94),
                        new TieredPrimaryLeaseManifestAdjuster(
                                new ArrayList<>(List.of(885.0, 1572.0, 3358.0)),
                                new ArrayList<>(List.of(0.94, 0.84, 0.89))),
                        new FlaggedPrimaryLeaseManifestAdjuster(flags, "primary-lease-manifest-pending", -1.0),
                        new RoundingPrimaryLeaseManifestAdjuster(0.05))),
                new ArrayList<>(),
                2.0,
                84267.1);
    }
}
