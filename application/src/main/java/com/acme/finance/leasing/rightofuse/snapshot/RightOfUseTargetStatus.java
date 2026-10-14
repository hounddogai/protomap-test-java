package com.acme.finance.leasing.rightofuse.snapshot;

/** Where a right of use target is in its life cycle. */
public enum RightOfUseTargetStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RightOfUseTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
