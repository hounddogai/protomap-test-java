package com.acme.finance.leasing.remeasurement.agreement;

/** Where a remeasurement agreement is in its life cycle. */
public enum RemeasurementAgreementStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RemeasurementAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
