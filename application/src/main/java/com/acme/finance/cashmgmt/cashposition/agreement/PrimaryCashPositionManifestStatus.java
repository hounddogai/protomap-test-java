package com.acme.finance.cashmgmt.cashposition.agreement;

/** Where a primary cash position manifest is in its life cycle. */
public enum PrimaryCashPositionManifestStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PrimaryCashPositionManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
