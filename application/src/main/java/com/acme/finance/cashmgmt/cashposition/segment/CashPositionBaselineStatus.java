package com.acme.finance.cashmgmt.cashposition.segment;

/** Where a cash position baseline is in its life cycle. */
public enum CashPositionBaselineStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CashPositionBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
