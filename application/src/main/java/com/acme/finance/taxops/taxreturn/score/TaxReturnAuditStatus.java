package com.acme.finance.taxops.taxreturn.score;

/** Where a tax return audit is in its life cycle. */
public enum TaxReturnAuditStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TaxReturnAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
