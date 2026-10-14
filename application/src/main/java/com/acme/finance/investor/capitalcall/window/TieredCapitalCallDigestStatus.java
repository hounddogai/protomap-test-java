package com.acme.finance.investor.capitalcall.window;

/** Where a tiered capital call digest is in its life cycle. */
public enum TieredCapitalCallDigestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TieredCapitalCallDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
