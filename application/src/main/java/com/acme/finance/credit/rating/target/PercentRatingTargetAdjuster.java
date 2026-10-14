package com.acme.finance.credit.rating.target;

public record PercentRatingTargetAdjuster(double percent) implements RatingTargetStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RatingTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
