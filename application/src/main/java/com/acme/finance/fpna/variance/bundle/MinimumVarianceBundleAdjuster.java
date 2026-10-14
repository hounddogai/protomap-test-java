package com.acme.finance.fpna.variance.bundle;

public record MinimumVarianceBundleAdjuster(double minimum) implements VarianceBundleStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(VarianceBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
