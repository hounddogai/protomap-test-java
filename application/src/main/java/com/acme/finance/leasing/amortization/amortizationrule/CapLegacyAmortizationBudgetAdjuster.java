package com.acme.finance.leasing.amortization.amortizationrule;

public record CapLegacyAmortizationBudgetAdjuster(double cap) implements LegacyAmortizationBudgetFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyAmortizationBudget item, double value) {
        return Math.min(value, cap);
    }
}
