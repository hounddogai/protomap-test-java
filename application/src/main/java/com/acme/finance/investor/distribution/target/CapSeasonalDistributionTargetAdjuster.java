package com.acme.finance.investor.distribution.target;

public record CapSeasonalDistributionTargetAdjuster(double cap) implements SeasonalDistributionTargetFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalDistributionTarget item, double value) {
        return Math.min(value, cap);
    }
}
