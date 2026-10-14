package com.acme.finance.leasing.lease.exception;

/** Where a primary lease manifest is in its life cycle. */
public enum PrimaryLeaseManifestStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PrimaryLeaseManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
