package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRightOfUseMetricAdjuster(double step) implements RightOfUseMetricAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RightOfUseMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
