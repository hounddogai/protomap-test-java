package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalVarianceAllocationAdjuster(double step) implements RegionalVarianceAllocationModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalVarianceAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
