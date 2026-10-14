package com.acme.finance.cashmgmt.sweep.manifest;

public final class SweepManifests {
    private SweepManifests() {}

    /** Starts a sweep manifest in status draft. */
    public static SweepManifest newSweepManifest(String code, String title) {
        return new SweepManifest(code, title, "", "", 0.0, "", SweepManifestStatus.DRAFT);
    }
}
