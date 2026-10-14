package com.acme.finance.fpna.variance.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyVarianceTargetAdjuster(double step) implements LegacyVarianceTargetFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyVarianceTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
