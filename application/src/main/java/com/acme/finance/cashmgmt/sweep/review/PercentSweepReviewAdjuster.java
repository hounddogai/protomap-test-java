package com.acme.finance.cashmgmt.sweep.review;

public record PercentSweepReviewAdjuster(double percent) implements SweepReviewFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SweepReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
