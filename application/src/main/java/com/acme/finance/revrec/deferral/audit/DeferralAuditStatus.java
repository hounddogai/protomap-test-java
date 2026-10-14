package com.acme.finance.revrec.deferral.audit;

/** Where a deferral audit is in its life cycle. */
public enum DeferralAuditStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    DeferralAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
