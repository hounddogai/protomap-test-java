package com.acme.finance.investor.distribution.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalDistributionTargetAdjuster(double step) implements SeasonalDistributionTargetFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalDistributionTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
