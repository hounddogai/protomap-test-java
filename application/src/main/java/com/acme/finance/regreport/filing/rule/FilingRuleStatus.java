package com.acme.finance.regreport.filing.rule;

/** Where a filing rule is in its life cycle. */
public enum FilingRuleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    FilingRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
