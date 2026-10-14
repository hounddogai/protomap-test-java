package com.acme.finance.leasing.rightofuse.tier;

/** Where a right of use slot is in its life cycle. */
public enum RightOfUseSlotStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    RightOfUseSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
