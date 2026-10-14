package com.acme.finance.leasing.remeasurement.template;

/** Where a weighted remeasurement ledger is in its life cycle. */
public enum WeightedRemeasurementLedgerStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    WeightedRemeasurementLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
