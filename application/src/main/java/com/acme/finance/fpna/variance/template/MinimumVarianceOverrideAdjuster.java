package com.acme.finance.fpna.variance.template;

public record MinimumVarianceOverrideAdjuster(double minimum) implements VarianceOverrideFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(VarianceOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
