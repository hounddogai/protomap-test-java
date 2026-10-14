package com.acme.finance.credit.rating.cycle;

public record PercentAdaptiveRatingMappingAdjuster(double percent) implements AdaptiveRatingMappingStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveRatingMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
