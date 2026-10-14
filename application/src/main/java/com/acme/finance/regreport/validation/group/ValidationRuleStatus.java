package com.acme.finance.regreport.validation.group;

/** Where a validation rule is in its life cycle. */
public enum ValidationRuleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ValidationRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
