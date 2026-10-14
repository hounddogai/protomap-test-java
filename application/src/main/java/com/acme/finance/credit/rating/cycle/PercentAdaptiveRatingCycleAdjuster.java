package com.acme.finance.credit.rating.cycle;

public record PercentAdaptiveRatingCycleAdjuster(double percent) implements AdaptiveRatingCycleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveRatingCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
