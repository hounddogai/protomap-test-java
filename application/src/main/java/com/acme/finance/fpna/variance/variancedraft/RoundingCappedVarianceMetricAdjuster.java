package com.acme.finance.fpna.variance.variancedraft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedVarianceMetricAdjuster(double step) implements CappedVarianceMetricAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedVarianceMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
