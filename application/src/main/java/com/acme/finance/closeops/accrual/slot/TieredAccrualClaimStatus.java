package com.acme.finance.closeops.accrual.slot;

/** Where a tiered accrual claim is in its life cycle. */
public enum TieredAccrualClaimStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TieredAccrualClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
