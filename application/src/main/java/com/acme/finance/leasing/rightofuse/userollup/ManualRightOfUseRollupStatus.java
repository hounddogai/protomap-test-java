package com.acme.finance.leasing.rightofuse.userollup;

/** Where a manual right of use rollup is in its life cycle. */
public enum ManualRightOfUseRollupStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ManualRightOfUseRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
