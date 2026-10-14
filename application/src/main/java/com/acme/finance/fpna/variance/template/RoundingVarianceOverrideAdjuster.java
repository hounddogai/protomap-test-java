package com.acme.finance.fpna.variance.template;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingVarianceOverrideAdjuster(double step) implements VarianceOverrideFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(VarianceOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
