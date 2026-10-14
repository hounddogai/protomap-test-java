package com.acme.finance.investor.distribution.manifest;

public final class PendingDistributionManifests {
    private PendingDistributionManifests() {}

    /** Starts a pending distribution manifest in status idle. */
    public static PendingDistributionManifest newPendingDistributionManifest(String code, String title) {
        return new PendingDistributionManifest(
                code,
                title,
                "",
                "",
                "",
                "",
                "",
                0.0,
                PendingDistributionManifestStatus.IDLE);
    }
}
