package com.acme.finance.fpna.variance.variancemanifest;

public final class FallbackVarianceManifests {
    private FallbackVarianceManifests() {}

    /** Starts a fallback variance manifest in status proposed. */
    public static FallbackVarianceManifest newFallbackVarianceManifest(String code, String title) {
        return new FallbackVarianceManifest(
                code,
                title,
                0,
                0.0,
                0,
                0,
                0.0,
                0,
                false,
                FallbackVarianceManifestStatus.PROPOSED);
    }
}
