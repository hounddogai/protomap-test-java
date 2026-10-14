package com.acme.finance.closeops.periodclose.budget;

import java.util.List;

public record TieredPeriodCloseBudgetAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PeriodCloseBudgetModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PeriodCloseBudget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
