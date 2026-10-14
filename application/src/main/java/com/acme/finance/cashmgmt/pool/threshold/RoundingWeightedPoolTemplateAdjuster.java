package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedPoolTemplateAdjuster(double step) implements WeightedPoolTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedPoolTemplate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
