package com.acme.finance.leasing.amortization.amortizationsummary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalAmortizationBudgetAdjuster(double step) implements SeasonalAmortizationBudgetModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalAmortizationBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
