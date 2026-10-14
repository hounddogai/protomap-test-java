package com.acme.finance.leasing.rightofuse.plan;

/** Where a primary right of use override is in its life cycle. */
public enum PrimaryRightOfUseOverrideStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PrimaryRightOfUseOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
