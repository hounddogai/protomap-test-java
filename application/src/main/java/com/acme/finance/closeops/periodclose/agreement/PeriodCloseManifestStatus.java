package com.acme.finance.closeops.periodclose.agreement;

/** Where a period close manifest is in its life cycle. */
public enum PeriodCloseManifestStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PeriodCloseManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
