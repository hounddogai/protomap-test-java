package com.acme.finance.cashmgmt.cashposition.draft;

/** Where a lenient cash position plan is in its life cycle. */
public enum LenientCashPositionPlanStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LenientCashPositionPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
