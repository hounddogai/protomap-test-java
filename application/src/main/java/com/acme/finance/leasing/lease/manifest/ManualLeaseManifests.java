package com.acme.finance.leasing.lease.manifest;

public final class ManualLeaseManifests {
    private ManualLeaseManifests() {}

    /** Starts a manual lease manifest in status draft. */
    public static ManualLeaseManifest newManualLeaseManifest(String code, String label) {
        return new ManualLeaseManifest(
                code,
                label,
                0.0,
                0.0,
                0,
                false,
                "",
                0,
                "",
                false,
                ManualLeaseManifestStatus.DRAFT);
    }
}
