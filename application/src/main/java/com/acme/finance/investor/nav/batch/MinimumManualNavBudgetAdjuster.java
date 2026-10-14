package com.acme.finance.investor.nav.batch;

public record MinimumManualNavBudgetAdjuster(double minimum) implements ManualNavBudgetFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualNavBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
