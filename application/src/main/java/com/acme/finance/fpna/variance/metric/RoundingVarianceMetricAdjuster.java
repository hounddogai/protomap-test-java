package com.acme.finance.fpna.variance.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingVarianceMetricAdjuster(double step) implements VarianceMetricFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(VarianceMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
