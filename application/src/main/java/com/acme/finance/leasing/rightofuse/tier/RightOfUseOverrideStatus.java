package com.acme.finance.leasing.rightofuse.tier;

/** Where a right of use override is in its life cycle. */
public enum RightOfUseOverrideStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RightOfUseOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
