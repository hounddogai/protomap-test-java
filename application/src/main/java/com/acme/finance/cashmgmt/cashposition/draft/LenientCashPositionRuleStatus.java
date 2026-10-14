package com.acme.finance.cashmgmt.cashposition.draft;

/** Where a lenient cash position rule is in its life cycle. */
public enum LenientCashPositionRuleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LenientCashPositionRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
