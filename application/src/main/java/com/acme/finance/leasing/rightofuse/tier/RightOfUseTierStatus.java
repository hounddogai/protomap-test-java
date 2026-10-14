package com.acme.finance.leasing.rightofuse.tier;

/** Where a right of use tier is in its life cycle. */
public enum RightOfUseTierStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RightOfUseTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
