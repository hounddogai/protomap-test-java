package com.acme.finance.taxops.provision.provisionpreference;

/** Where a seasonal provision adjustment is in its life cycle. */
public enum SeasonalProvisionAdjustmentStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    SeasonalProvisionAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
