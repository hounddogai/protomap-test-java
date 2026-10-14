package com.acme.finance.leasing.amortization.amortizationsummary;

public record MinimumSeasonalAmortizationBudgetAdjuster(double minimum) implements SeasonalAmortizationBudgetModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalAmortizationBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
