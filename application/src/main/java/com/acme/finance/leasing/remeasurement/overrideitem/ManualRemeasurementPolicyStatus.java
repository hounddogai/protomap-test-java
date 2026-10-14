package com.acme.finance.leasing.remeasurement.overrideitem;

/** Where a manual remeasurement policy is in its life cycle. */
public enum ManualRemeasurementPolicyStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ManualRemeasurementPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
