package com.acme.finance.revrec.deferral.mapping;

/** Where a deferral rule is in its life cycle. */
public enum DeferralRuleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    DeferralRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
