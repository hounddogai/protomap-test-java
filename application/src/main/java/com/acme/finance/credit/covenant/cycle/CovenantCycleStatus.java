package com.acme.finance.credit.covenant.cycle;

/** Where a covenant cycle is in its life cycle. */
public enum CovenantCycleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CovenantCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
