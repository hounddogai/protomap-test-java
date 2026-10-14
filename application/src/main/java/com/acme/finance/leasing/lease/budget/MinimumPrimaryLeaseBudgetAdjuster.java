package com.acme.finance.leasing.lease.budget;

public record MinimumPrimaryLeaseBudgetAdjuster(double minimum) implements PrimaryLeaseBudgetModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryLeaseBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
