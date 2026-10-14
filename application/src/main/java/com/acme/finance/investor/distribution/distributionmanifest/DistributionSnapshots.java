package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;

public final class DistributionSnapshots {
    private DistributionSnapshots() {}

    /** Starts a distribution snapshot in status created. */
    public static DistributionSnapshot newDistributionSnapshot(String code, String title) {
        return new DistributionSnapshot(
                code,
                title,
                false,
                false,
                0,
                new ArrayList<>(),
                DistributionSnapshotStatus.CREATED);
    }
}
