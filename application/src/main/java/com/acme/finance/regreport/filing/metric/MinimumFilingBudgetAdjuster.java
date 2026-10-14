package com.acme.finance.regreport.filing.metric;

public record MinimumFilingBudgetAdjuster(double minimum) implements FilingBudgetStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FilingBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
