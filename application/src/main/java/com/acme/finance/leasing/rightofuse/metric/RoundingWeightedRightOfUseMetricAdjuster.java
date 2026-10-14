package com.acme.finance.leasing.rightofuse.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedRightOfUseMetricAdjuster(double step) implements WeightedRightOfUseMetricAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedRightOfUseMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
