package com.acme.finance.fpna.variance.target;

public record PercentLegacyVarianceTargetAdjuster(double percent) implements LegacyVarianceTargetFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyVarianceTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
