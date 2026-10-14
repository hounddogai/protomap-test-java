package com.acme.finance.investor.distribution.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDistributionRollupAdjuster(double step) implements DistributionRollupFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DistributionRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
