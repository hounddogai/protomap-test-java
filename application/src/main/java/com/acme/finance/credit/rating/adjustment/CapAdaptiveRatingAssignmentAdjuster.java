package com.acme.finance.credit.rating.adjustment;

public record CapAdaptiveRatingAssignmentAdjuster(double cap) implements AdaptiveRatingAssignmentStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveRatingAssignment item, double value) {
        return Math.min(value, cap);
    }
}
