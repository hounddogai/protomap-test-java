package com.acme.finance.closeops.elimination.threshold;

public final class FallbackEliminationManifests {
    private FallbackEliminationManifests() {}

    /** Starts a fallback elimination manifest in status created. */
    public static FallbackEliminationManifest newFallbackEliminationManifest(String code, String name) {
        return new FallbackEliminationManifest(
                code,
                name,
                0,
                "",
                0.0,
                "",
                0.0,
                false,
                FallbackEliminationManifestStatus.CREATED);
    }
}
