package com.acme.finance.investor.distribution.distributionsnapshot;

public final class LenientDistributionManifests {
    private LenientDistributionManifests() {}

    /** Starts a lenient distribution manifest in status requested. */
    public static LenientDistributionManifest newLenientDistributionManifest(String code, String title) {
        return new LenientDistributionManifest(
                code,
                title,
                "",
                "",
                0.0,
                0,
                "",
                0.0,
                0.0,
                LenientDistributionManifestStatus.REQUESTED);
    }
}
