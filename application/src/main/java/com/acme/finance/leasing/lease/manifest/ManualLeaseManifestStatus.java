package com.acme.finance.leasing.lease.manifest;

/** Where a manual lease manifest is in its life cycle. */
public enum ManualLeaseManifestStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ManualLeaseManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
