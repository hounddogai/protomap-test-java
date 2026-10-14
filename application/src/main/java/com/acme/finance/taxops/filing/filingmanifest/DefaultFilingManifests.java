package com.acme.finance.taxops.filing.filingmanifest;

public final class DefaultFilingManifests {
    private DefaultFilingManifests() {}

    /** Starts a default filing manifest in status idle. */
    public static DefaultFilingManifest newDefaultFilingManifest(String code, String name) {
        return new DefaultFilingManifest(code, name, "", 0, 0.0, "", 0, DefaultFilingManifestStatus.IDLE);
    }
}
