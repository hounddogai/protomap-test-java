package com.acme.finance.fpna.driver.metric;

public record MinimumAdaptiveDriverBaselineAdjuster(double minimum) implements AdaptiveDriverBaselineStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveDriverBaseline item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
