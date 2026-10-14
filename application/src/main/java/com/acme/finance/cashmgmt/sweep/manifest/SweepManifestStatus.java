package com.acme.finance.cashmgmt.sweep.manifest;

/** Where a sweep manifest is in its life cycle. */
public enum SweepManifestStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    SweepManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
