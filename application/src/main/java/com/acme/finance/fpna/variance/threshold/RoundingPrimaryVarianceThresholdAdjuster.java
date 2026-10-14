package com.acme.finance.fpna.variance.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryVarianceThresholdAdjuster(double step) implements PrimaryVarianceThresholdModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryVarianceThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
