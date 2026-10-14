package com.acme.finance.leasing.lease.exception;

public final class LeaseManifests {
    private LeaseManifests() {}

    /** Starts a lease manifest in status open. */
    public static LeaseManifest newLeaseManifest(String code, String name) {
        return new LeaseManifest(code, name, 0.0, false, 0.0, "", 0, "", LeaseManifestStatus.OPEN);
    }
}
