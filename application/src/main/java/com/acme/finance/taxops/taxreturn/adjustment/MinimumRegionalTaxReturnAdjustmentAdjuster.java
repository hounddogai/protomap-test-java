package com.acme.finance.taxops.taxreturn.adjustment;

public record MinimumRegionalTaxReturnAdjustmentAdjuster(
        double minimum) implements RegionalTaxReturnAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalTaxReturnAdjustment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
