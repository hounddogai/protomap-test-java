package com.acme.finance.closeops.periodclose.rule;

import java.util.List;

public record TieredPeriodCloseRuleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PeriodCloseRuleModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PeriodCloseRule item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
