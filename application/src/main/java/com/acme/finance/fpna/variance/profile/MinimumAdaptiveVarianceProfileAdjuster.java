package com.acme.finance.fpna.variance.profile;

public record MinimumAdaptiveVarianceProfileAdjuster(double minimum) implements AdaptiveVarianceProfileStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveVarianceProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
