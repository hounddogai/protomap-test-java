package com.acme.finance.leasing.remeasurement.plan;

/** Where a lenient remeasurement ledger is in its life cycle. */
public enum LenientRemeasurementLedgerStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LenientRemeasurementLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
