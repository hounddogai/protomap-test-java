package com.acme.finance.leasing.amortization.group;

public record MinimumAmortizationBudgetAdjuster(double minimum) implements AmortizationBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AmortizationBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
