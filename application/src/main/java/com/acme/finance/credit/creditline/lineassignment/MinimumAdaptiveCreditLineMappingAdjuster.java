package com.acme.finance.credit.creditline.lineassignment;

public record MinimumAdaptiveCreditLineMappingAdjuster(double minimum) implements AdaptiveCreditLineMappingModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveCreditLineMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
