package com.acme.finance.credit.limitbreach.agreement;

/** Where a limit breach quota is in its life cycle. */
public enum LimitBreachQuotaStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LimitBreachQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
