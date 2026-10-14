package com.acme.finance.leasing.amortization.amortizationrule;

public record PercentLegacyAmortizationBudgetAdjuster(double percent) implements LegacyAmortizationBudgetFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyAmortizationBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
