package com.acme.finance.credit.limitbreach.batch;

/** Where a limit breach batch is in its life cycle. */
public enum LimitBreachBatchStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LimitBreachBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
