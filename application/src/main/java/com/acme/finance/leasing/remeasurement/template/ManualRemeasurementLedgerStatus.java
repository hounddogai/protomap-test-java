package com.acme.finance.leasing.remeasurement.template;

/** Where a manual remeasurement ledger is in its life cycle. */
public enum ManualRemeasurementLedgerStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ManualRemeasurementLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
