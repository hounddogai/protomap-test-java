package com.acme.finance.fpna.variance.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingVarianceAllocationAdjuster(double step) implements VarianceAllocationModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(VarianceAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
