package com.acme.finance.credit.rating.budget;

public record CapPrimaryRatingPlanAdjuster(double cap) implements PrimaryRatingPlanAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryRatingPlan item, double value) {
        return Math.min(value, cap);
    }
}
