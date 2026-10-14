package com.acme.finance.fpna.variance.baseline;

public record MinimumVarianceBaselineAdjuster(double minimum) implements VarianceBaselineAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(VarianceBaseline item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
