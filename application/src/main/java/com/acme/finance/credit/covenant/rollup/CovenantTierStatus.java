package com.acme.finance.credit.covenant.rollup;

/** Where a covenant tier is in its life cycle. */
public enum CovenantTierStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CovenantTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
