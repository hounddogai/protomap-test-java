package com.acme.finance.taxops.provision.summary;

/** Where a global provision baseline is in its life cycle. */
public enum GlobalProvisionBaselineStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    GlobalProvisionBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
