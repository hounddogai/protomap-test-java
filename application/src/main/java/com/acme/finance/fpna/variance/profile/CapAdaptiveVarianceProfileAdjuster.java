package com.acme.finance.fpna.variance.profile;

public record CapAdaptiveVarianceProfileAdjuster(double cap) implements AdaptiveVarianceProfileStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveVarianceProfile item, double value) {
        return Math.min(value, cap);
    }
}
