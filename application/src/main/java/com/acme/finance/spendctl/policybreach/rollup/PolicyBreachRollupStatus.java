package com.acme.finance.spendctl.policybreach.rollup;

/** Where a policy breach rollup is in its life cycle. */
public enum PolicyBreachRollupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PolicyBreachRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
