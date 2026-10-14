package com.acme.finance.leasing.lease.budget;

public final class GlobalLeaseManifests {
    private GlobalLeaseManifests() {}

    /** Starts a global lease manifest in status proposed. */
    public static GlobalLeaseManifest newGlobalLeaseManifest(String code, String title) {
        return new GlobalLeaseManifest(
                code,
                title,
                0.0,
                false,
                0,
                0.0,
                false,
                0.0,
                0,
                0.0,
                0.0,
                GlobalLeaseManifestStatus.PROPOSED);
    }
}
