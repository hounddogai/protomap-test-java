package com.acme.finance.investor.distribution.batch;

public final class RegionalDistributionManifests {
    private RegionalDistributionManifests() {}

    /** Starts a regional distribution manifest in status idle. */
    public static RegionalDistributionManifest newRegionalDistributionManifest(String code, String title) {
        return new RegionalDistributionManifest(
                code,
                title,
                0,
                0,
                0,
                "",
                0,
                false,
                "",
                0.0,
                RegionalDistributionManifestStatus.IDLE);
    }
}
