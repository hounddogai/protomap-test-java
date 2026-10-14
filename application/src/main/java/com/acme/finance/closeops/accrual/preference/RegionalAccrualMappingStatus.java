package com.acme.finance.closeops.accrual.preference;

/** Where a regional accrual mapping is in its life cycle. */
public enum RegionalAccrualMappingStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RegionalAccrualMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
