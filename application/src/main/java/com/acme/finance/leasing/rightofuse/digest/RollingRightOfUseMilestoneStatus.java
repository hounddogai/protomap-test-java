package com.acme.finance.leasing.rightofuse.digest;

/** Where a rolling right of use milestone is in its life cycle. */
public enum RollingRightOfUseMilestoneStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RollingRightOfUseMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
