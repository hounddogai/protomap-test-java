package com.acme.finance.closeops.reconciliation.reconciliationaudit;

/** Where a reconciliation policy is in its life cycle. */
public enum ReconciliationPolicyStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ReconciliationPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
