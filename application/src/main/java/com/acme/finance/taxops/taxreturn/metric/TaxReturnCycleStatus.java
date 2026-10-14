package com.acme.finance.taxops.taxreturn.metric;

/** Where a tax return cycle is in its life cycle. */
public enum TaxReturnCycleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    TaxReturnCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
