package com.acme.finance.credit.rating.audit;

public record PercentRatingOverrideAdjuster(double percent) implements RatingOverrideStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RatingOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
