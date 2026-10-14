package com.acme.finance.closeops.periodclose.rollup;

/** Where a period close rollup is in its life cycle. */
public enum PeriodCloseRollupStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PeriodCloseRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
