package com.acme.finance.fpna.variance.profile;

public record PercentAdaptiveVarianceProfileAdjuster(double percent) implements AdaptiveVarianceProfileStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveVarianceProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
