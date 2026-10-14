package com.acme.finance.cashmgmt.cashposition.positionrule;

public record MinimumSeasonalCashPositionRuleAdjuster(double minimum) implements SeasonalCashPositionRuleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalCashPositionRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
