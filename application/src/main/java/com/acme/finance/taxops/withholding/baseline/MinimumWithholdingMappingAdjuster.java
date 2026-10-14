package com.acme.finance.taxops.withholding.baseline;

public record MinimumWithholdingMappingAdjuster(double minimum) implements WithholdingMappingStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WithholdingMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
