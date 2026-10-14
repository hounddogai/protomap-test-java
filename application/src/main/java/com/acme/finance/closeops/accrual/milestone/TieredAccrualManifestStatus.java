package com.acme.finance.closeops.accrual.milestone;

/** Where a tiered accrual manifest is in its life cycle. */
public enum TieredAccrualManifestStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    TieredAccrualManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
