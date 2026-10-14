package com.acme.finance.leasing.remeasurement.policy;

/** Where a remeasurement policy is in its life cycle. */
public enum RemeasurementPolicyStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RemeasurementPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
