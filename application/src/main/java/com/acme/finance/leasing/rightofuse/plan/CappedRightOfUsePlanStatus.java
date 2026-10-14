package com.acme.finance.leasing.rightofuse.plan;

/** Where a capped right of use plan is in its life cycle. */
public enum CappedRightOfUsePlanStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CappedRightOfUsePlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
