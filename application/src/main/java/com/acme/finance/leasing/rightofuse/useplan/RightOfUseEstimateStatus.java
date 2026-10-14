package com.acme.finance.leasing.rightofuse.useplan;

/** Where a right of use estimate is in its life cycle. */
public enum RightOfUseEstimateStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RightOfUseEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
