package com.acme.finance.credit.covenant.preference;

/** Where a covenant preference is in its life cycle. */
public enum CovenantPreferenceStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CovenantPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
