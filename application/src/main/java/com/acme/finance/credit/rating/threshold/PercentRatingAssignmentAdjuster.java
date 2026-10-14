package com.acme.finance.credit.rating.threshold;

public record PercentRatingAssignmentAdjuster(double percent) implements RatingAssignmentModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RatingAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
