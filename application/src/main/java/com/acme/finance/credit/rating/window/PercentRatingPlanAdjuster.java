package com.acme.finance.credit.rating.window;

public record PercentRatingPlanAdjuster(double percent) implements RatingPlanAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RatingPlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
