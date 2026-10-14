package com.acme.finance.fpna.variance.group;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingVarianceExceptionAdjuster(double step) implements VarianceExceptionFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(VarianceException item, double value) {
        return Numbers.roundTo(value, step);
    }
}
