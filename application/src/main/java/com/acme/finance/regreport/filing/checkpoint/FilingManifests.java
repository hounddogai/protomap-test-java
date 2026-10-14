package com.acme.finance.regreport.filing.checkpoint;

public final class FilingManifests {
    private FilingManifests() {}

    /** Starts a filing manifest in status open. */
    public static FilingManifest newFilingManifest(String code, String name) {
        return new FilingManifest(code, name, 0.0, 0, 0, FilingManifestStatus.OPEN);
    }
}
