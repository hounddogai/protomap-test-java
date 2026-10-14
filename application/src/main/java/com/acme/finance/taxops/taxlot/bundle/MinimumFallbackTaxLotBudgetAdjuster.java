package com.acme.finance.taxops.taxlot.bundle;

public record MinimumFallbackTaxLotBudgetAdjuster(double minimum) implements FallbackTaxLotBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackTaxLotBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
