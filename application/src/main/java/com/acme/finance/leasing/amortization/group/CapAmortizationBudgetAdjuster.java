package com.acme.finance.leasing.amortization.group;

public record CapAmortizationBudgetAdjuster(double cap) implements AmortizationBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AmortizationBudget item, double value) {
        return Math.min(value, cap);
    }
}
