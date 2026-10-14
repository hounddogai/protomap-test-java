package com.acme.finance.fpna.variance.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingVarianceTierAdjuster(double step) implements VarianceTierFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(VarianceTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
