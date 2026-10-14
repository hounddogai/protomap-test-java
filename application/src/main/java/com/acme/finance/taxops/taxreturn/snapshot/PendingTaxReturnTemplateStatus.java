package com.acme.finance.taxops.taxreturn.snapshot;

/** Where a pending tax return template is in its life cycle. */
public enum PendingTaxReturnTemplateStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PendingTaxReturnTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
