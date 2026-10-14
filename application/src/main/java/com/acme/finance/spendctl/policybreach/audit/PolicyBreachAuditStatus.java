package com.acme.finance.spendctl.policybreach.audit;

/** Where a policy breach audit is in its life cycle. */
public enum PolicyBreachAuditStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PolicyBreachAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
