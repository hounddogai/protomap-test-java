package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.List;

public record TieredSeasonalAmortizationBudgetAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalAmortizationBudgetModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalAmortizationBudget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
