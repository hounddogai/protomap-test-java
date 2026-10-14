package com.acme.finance.fpna.variance.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingVariancePolicyAdjuster(double step) implements VariancePolicyAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(VariancePolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
