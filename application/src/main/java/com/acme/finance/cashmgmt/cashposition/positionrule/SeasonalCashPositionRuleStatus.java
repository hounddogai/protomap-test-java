package com.acme.finance.cashmgmt.cashposition.positionrule;

/** Where a seasonal cash position rule is in its life cycle. */
public enum SeasonalCashPositionRuleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    SeasonalCashPositionRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
