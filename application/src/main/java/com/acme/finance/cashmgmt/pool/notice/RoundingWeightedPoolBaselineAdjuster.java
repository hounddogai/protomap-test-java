package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedPoolBaselineAdjuster(double step) implements WeightedPoolBaselineStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedPoolBaseline item, double value) {
        return Numbers.roundTo(value, step);
    }
}
