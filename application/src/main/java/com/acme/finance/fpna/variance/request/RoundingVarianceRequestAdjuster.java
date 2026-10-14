package com.acme.finance.fpna.variance.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingVarianceRequestAdjuster(double step) implements VarianceRequestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(VarianceRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
