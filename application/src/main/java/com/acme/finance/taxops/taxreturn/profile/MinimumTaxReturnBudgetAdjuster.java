package com.acme.finance.taxops.taxreturn.profile;

public record MinimumTaxReturnBudgetAdjuster(double minimum) implements TaxReturnBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxReturnBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
