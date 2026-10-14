package com.acme.finance.taxops.withholding.estimate;

/** Where a withholding audit is in its life cycle. */
public enum WithholdingAuditStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    WithholdingAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
