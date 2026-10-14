package com.acme.finance.fpna.variance.group;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingVarianceGroupAdjuster(double step) implements VarianceGroupAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(VarianceGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
