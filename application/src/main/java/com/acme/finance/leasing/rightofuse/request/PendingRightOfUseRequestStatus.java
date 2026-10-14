package com.acme.finance.leasing.rightofuse.request;

/** Where a pending right of use request is in its life cycle. */
public enum PendingRightOfUseRequestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PendingRightOfUseRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
