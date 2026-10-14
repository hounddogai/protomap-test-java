package com.acme.finance.fpna.variance.variancebundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictVarianceThresholdAdjuster(double step) implements StrictVarianceThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictVarianceThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
