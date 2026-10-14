package com.acme.finance.fpna.variance.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingVarianceThresholdAdjuster(double step) implements VarianceThresholdModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(VarianceThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
