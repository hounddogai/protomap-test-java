package com.acme.finance.closeops.accrual.quota;

/** Where a pending accrual quota is in its life cycle. */
public enum PendingAccrualQuotaStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PendingAccrualQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
