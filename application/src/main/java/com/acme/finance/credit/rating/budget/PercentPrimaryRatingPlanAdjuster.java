package com.acme.finance.credit.rating.budget;

public record PercentPrimaryRatingPlanAdjuster(double percent) implements PrimaryRatingPlanAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryRatingPlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
