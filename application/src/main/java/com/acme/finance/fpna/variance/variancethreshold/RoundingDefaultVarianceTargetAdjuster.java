package com.acme.finance.fpna.variance.variancethreshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultVarianceTargetAdjuster(double step) implements DefaultVarianceTargetFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultVarianceTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
