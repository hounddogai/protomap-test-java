package com.acme.finance.credit.rating.threshold;

public record CapRatingAssignmentAdjuster(double cap) implements RatingAssignmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RatingAssignment item, double value) {
        return Math.min(value, cap);
    }
}
