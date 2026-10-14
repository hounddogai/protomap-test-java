package com.acme.finance.fpna.variance.forecast;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingVarianceItemAdjuster(double step) implements VarianceItemFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(VarianceItem item, double value) {
        return Numbers.roundTo(value, step);
    }
}
