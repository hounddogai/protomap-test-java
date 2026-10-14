package com.acme.finance.credit.covenant.preference;

/** Where a covenant override is in its life cycle. */
public enum CovenantOverrideStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CovenantOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
