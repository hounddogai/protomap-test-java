package com.acme.finance.closeops.periodclose.tier;

/** Where a manual period close tier is in its life cycle. */
public enum ManualPeriodCloseTierStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ManualPeriodCloseTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
