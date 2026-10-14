package com.acme.finance.credit.creditline.budget;

public record MinimumDefaultCreditLineBudgetAdjuster(double minimum) implements DefaultCreditLineBudgetFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultCreditLineBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
