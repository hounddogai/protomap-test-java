package com.acme.finance.closeops.accrual.ledger;

/** Where a tiered accrual segment is in its life cycle. */
public enum TieredAccrualSegmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TieredAccrualSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
