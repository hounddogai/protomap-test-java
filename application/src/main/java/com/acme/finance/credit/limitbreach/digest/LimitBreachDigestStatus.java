package com.acme.finance.credit.limitbreach.digest;

/** Where a limit breach digest is in its life cycle. */
public enum LimitBreachDigestStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LimitBreachDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
