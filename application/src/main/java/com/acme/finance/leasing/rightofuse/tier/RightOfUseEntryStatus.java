package com.acme.finance.leasing.rightofuse.tier;

/** Where a right of use entry is in its life cycle. */
public enum RightOfUseEntryStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RightOfUseEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
