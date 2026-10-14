package com.acme.finance.spendctl.spendlimit.allocation;

/** Where a regional spend limit manifest is in its life cycle. */
public enum RegionalSpendLimitManifestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RegionalSpendLimitManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
