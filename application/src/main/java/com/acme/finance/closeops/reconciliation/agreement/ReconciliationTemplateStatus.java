package com.acme.finance.closeops.reconciliation.agreement;

/** Where a reconciliation template is in its life cycle. */
public enum ReconciliationTemplateStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ReconciliationTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
