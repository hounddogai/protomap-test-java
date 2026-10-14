package com.acme.finance.credit.rating.target;

public record CapCappedRatingPlanAdjuster(double cap) implements CappedRatingPlanStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedRatingPlan item, double value) {
        return Math.min(value, cap);
    }
}
