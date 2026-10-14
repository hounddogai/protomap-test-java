package com.acme.finance.fpna.variance.variancethreshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyVarianceClaimAdjuster(double step) implements LegacyVarianceClaimFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyVarianceClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
