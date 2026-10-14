package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingVarianceAdjustmentAdjuster(double step) implements VarianceAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(VarianceAdjustment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
