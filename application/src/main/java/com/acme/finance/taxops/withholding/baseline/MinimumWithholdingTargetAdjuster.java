package com.acme.finance.taxops.withholding.baseline;

public record MinimumWithholdingTargetAdjuster(double minimum) implements WithholdingTargetAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WithholdingTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
