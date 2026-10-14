package com.acme.finance.closeops.elimination.rule;

/** Where a seasonal elimination rule is in its life cycle. */
public enum SeasonalEliminationRuleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    SeasonalEliminationRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
