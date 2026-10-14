package com.acme.finance.cashmgmt.cashposition.positionrule;

public final class SeasonalCashPositionRules {
    private SeasonalCashPositionRules() {}

    /** Starts a seasonal cash position rule in status created. */
    public static SeasonalCashPositionRule newSeasonalCashPositionRule(String code, String name) {
        return new SeasonalCashPositionRule(
                code,
                name,
                0.0,
                0.0,
                0,
                "",
                0.0,
                "",
                0,
                0.0,
                0,
                SeasonalCashPositionRuleStatus.CREATED);
    }
}
