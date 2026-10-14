package com.acme.finance.closeops.reconciliation.reconciliationgroup;

/** Where a tiered reconciliation ledger is in its life cycle. */
public enum TieredReconciliationLedgerStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TieredReconciliationLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
