package com.acme.finance.taxops.filing.manifest;

public final class AdaptiveFilingManifests {
    private AdaptiveFilingManifests() {}

    /** Starts a adaptive filing manifest in status idle. */
    public static AdaptiveFilingManifest newAdaptiveFilingManifest(String code, String label) {
        return new AdaptiveFilingManifest(code, label, 0, 0, "", AdaptiveFilingManifestStatus.IDLE);
    }
}
