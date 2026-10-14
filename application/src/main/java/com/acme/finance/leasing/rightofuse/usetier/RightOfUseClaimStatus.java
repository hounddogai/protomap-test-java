package com.acme.finance.leasing.rightofuse.usetier;

/** Where a right of use claim is in its life cycle. */
public enum RightOfUseClaimStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    RightOfUseClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
