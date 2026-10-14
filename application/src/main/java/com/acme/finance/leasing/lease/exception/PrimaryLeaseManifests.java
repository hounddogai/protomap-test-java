package com.acme.finance.leasing.lease.exception;

public final class PrimaryLeaseManifests {
    private PrimaryLeaseManifests() {}

    /** Starts a primary lease manifest in status draft. */
    public static PrimaryLeaseManifest newPrimaryLeaseManifest(String code, String name) {
        return new PrimaryLeaseManifest(code, name, 0, "", "", 0, PrimaryLeaseManifestStatus.DRAFT);
    }
}
