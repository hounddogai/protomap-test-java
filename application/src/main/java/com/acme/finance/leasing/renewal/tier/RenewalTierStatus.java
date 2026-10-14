package com.acme.finance.leasing.renewal.tier;

/** Where a renewal tier is in its life cycle. */
public enum RenewalTierStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RenewalTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
