package com.acme.finance.investor.distribution.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalDistributionEstimateAdjuster(
        double step) implements SeasonalDistributionEstimateModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalDistributionEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
