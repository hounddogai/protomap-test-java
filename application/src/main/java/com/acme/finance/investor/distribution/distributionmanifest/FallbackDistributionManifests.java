package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.HashMap;

public final class FallbackDistributionManifests {
    private FallbackDistributionManifests() {}

    /** Starts a fallback distribution manifest in status proposed. */
    public static FallbackDistributionManifest newFallbackDistributionManifest(String code, String name) {
        return new FallbackDistributionManifest(
                code,
                name,
                "",
                0,
                0.0,
                new HashMap<>(),
                "",
                FallbackDistributionManifestStatus.PROPOSED);
    }
}
