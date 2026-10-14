package com.acme.finance.leasing.lease.agreement;

public record MinimumGlobalLeaseBudgetAdjuster(double minimum) implements GlobalLeaseBudgetFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalLeaseBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
