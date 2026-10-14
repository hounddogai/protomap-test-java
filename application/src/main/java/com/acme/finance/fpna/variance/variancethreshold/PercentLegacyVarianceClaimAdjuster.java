package com.acme.finance.fpna.variance.variancethreshold;

public record PercentLegacyVarianceClaimAdjuster(double percent) implements LegacyVarianceClaimFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyVarianceClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
