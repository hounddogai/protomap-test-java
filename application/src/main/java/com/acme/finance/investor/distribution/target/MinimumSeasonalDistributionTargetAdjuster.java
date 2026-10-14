package com.acme.finance.investor.distribution.target;

public record MinimumSeasonalDistributionTargetAdjuster(double minimum) implements SeasonalDistributionTargetFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalDistributionTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
