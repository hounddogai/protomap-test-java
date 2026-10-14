package com.acme.finance.closeops.periodclose.closeestimate;

public record PercentSeasonalPeriodCloseBatchAdjuster(double percent) implements SeasonalPeriodCloseBatchAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalPeriodCloseBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
