package com.acme.finance.fpna.driver.metric;

public record PercentAdaptiveDriverBaselineAdjuster(double percent) implements AdaptiveDriverBaselineStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveDriverBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
