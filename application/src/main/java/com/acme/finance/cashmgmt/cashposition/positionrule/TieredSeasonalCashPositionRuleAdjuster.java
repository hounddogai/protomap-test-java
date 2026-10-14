package com.acme.finance.cashmgmt.cashposition.positionrule;

import java.util.List;

public record TieredSeasonalCashPositionRuleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalCashPositionRuleFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalCashPositionRule item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
