package com.acme.finance.taxops.withholding.manifest;

public final class AdaptiveWithholdingManifests {
    private AdaptiveWithholdingManifests() {}

    /** Starts a adaptive withholding manifest in status draft. */
    public static AdaptiveWithholdingManifest newAdaptiveWithholdingManifest(String code, String title) {
        return new AdaptiveWithholdingManifest(
                code,
                title,
                "",
                0.0,
                0,
                0.0,
                0,
                "",
                0.0,
                AdaptiveWithholdingManifestStatus.DRAFT);
    }
}
