package com.acme.finance.taxops.filing.adjustment;

public record MinimumFilingAdjustmentAdjuster(double minimum) implements FilingAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FilingAdjustment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
