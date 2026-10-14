package com.acme.finance.credit.creditline.assignment;

public final class AdaptiveCreditLineManifests {
    private AdaptiveCreditLineManifests() {}

    /** Starts a adaptive credit line manifest in status proposed. */
    public static AdaptiveCreditLineManifest newAdaptiveCreditLineManifest(String code, String label) {
        return new AdaptiveCreditLineManifest(
                code,
                label,
                false,
                0,
                0.0,
                "",
                false,
                "",
                0.0,
                AdaptiveCreditLineManifestStatus.PROPOSED);
    }
}
