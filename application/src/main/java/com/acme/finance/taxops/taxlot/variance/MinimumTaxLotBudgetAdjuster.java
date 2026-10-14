package com.acme.finance.taxops.taxlot.variance;

public record MinimumTaxLotBudgetAdjuster(double minimum) implements TaxLotBudgetModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxLotBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
