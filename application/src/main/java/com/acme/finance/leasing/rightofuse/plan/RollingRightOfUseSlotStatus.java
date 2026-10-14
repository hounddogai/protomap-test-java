package com.acme.finance.leasing.rightofuse.plan;

/** Where a rolling right of use slot is in its life cycle. */
public enum RollingRightOfUseSlotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RollingRightOfUseSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
