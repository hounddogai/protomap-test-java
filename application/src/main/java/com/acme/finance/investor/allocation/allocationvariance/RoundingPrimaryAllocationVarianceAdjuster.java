package com.acme.finance.investor.allocation.allocationvariance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryAllocationVarianceAdjuster(double step) implements PrimaryAllocationVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryAllocationVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
