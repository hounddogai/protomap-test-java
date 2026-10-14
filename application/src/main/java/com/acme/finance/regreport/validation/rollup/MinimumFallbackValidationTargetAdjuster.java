package com.acme.finance.regreport.validation.rollup;

public record MinimumFallbackValidationTargetAdjuster(double minimum) implements FallbackValidationTargetModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackValidationTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
