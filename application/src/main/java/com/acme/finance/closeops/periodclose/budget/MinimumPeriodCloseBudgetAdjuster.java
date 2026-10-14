package com.acme.finance.closeops.periodclose.budget;

public record MinimumPeriodCloseBudgetAdjuster(double minimum) implements PeriodCloseBudgetModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PeriodCloseBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
