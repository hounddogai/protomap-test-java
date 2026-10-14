package com.acme.finance.investor.distribution.rollup;

public record MinimumDistributionRollupAdjuster(double minimum) implements DistributionRollupFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DistributionRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
