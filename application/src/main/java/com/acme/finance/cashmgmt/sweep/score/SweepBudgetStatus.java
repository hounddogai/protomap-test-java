package com.acme.finance.cashmgmt.sweep.score;

/** Where a sweep budget is in its life cycle. */
public enum SweepBudgetStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    SweepBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
