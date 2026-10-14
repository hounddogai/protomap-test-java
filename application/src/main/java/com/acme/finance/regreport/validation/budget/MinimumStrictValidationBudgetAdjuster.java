package com.acme.finance.regreport.validation.budget;

public record MinimumStrictValidationBudgetAdjuster(double minimum) implements StrictValidationBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictValidationBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
