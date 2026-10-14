package com.acme.finance.cashmgmt.cashposition.positionrule;

public record PercentSeasonalCashPositionRuleAdjuster(double percent) implements SeasonalCashPositionRuleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalCashPositionRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
