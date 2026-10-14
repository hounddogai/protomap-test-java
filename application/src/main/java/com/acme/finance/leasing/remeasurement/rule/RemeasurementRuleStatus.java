package com.acme.finance.leasing.remeasurement.rule;

/** Where a remeasurement rule is in its life cycle. */
public enum RemeasurementRuleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RemeasurementRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
