package com.acme.finance.fpna.variance.variancethreshold;

public record MinimumLegacyVarianceClaimAdjuster(double minimum) implements LegacyVarianceClaimFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyVarianceClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
