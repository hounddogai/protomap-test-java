package com.acme.finance.credit.rating.target;

public record PercentCappedRatingPlanAdjuster(double percent) implements CappedRatingPlanStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedRatingPlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
