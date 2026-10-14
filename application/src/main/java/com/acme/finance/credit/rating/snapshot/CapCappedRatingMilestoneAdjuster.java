package com.acme.finance.credit.rating.snapshot;

public record CapCappedRatingMilestoneAdjuster(double cap) implements CappedRatingMilestoneStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedRatingMilestone item, double value) {
        return Math.min(value, cap);
    }
}
