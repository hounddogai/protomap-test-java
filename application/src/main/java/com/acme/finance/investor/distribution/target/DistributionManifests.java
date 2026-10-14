package com.acme.finance.investor.distribution.target;

public final class DistributionManifests {
    private DistributionManifests() {}

    /** Starts a distribution manifest in status created. */
    public static DistributionManifest newDistributionManifest(String code, String title) {
        return new DistributionManifest(code, title, 0.0, 0, 0.0, "", 0.0, 0, DistributionManifestStatus.CREATED);
    }
}
