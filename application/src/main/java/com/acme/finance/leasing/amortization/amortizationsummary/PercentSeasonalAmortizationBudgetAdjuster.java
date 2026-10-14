package com.acme.finance.leasing.amortization.amortizationsummary;

public record PercentSeasonalAmortizationBudgetAdjuster(double percent) implements SeasonalAmortizationBudgetModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalAmortizationBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
