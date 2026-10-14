package com.acme.finance.leasing.rightofuse.tier;

/** Where a right of use request is in its life cycle. */
public enum RightOfUseRequestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RightOfUseRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
