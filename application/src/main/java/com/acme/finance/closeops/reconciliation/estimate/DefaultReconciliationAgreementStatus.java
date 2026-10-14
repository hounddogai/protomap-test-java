package com.acme.finance.closeops.reconciliation.estimate;

/** Where a default reconciliation agreement is in its life cycle. */
public enum DefaultReconciliationAgreementStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    DefaultReconciliationAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
