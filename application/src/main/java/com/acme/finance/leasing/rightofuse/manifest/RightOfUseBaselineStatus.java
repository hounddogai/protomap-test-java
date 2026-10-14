package com.acme.finance.leasing.rightofuse.manifest;

/** Where a right of use baseline is in its life cycle. */
public enum RightOfUseBaselineStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RightOfUseBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
