package com.acme.finance.credit.rating.adjustment;

public record PercentAdaptiveRatingAssignmentAdjuster(double percent) implements AdaptiveRatingAssignmentStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveRatingAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
