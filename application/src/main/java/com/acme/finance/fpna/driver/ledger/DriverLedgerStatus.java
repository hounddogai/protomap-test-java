package com.acme.finance.fpna.driver.ledger;

/** Where a driver ledger is in its life cycle. */
public enum DriverLedgerStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    DriverLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
