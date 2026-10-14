package com.acme.finance.investor.distribution.estimate;

public record PercentSeasonalDistributionEstimateAdjuster(
        double percent) implements SeasonalDistributionEstimateModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalDistributionEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
