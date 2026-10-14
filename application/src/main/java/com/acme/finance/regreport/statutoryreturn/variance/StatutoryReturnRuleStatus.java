package com.acme.finance.regreport.statutoryreturn.variance;

/** Where a statutory return rule is in its life cycle. */
public enum StatutoryReturnRuleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    StatutoryReturnRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
