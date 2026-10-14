package com.acme.finance.fpna.planversion.request;

public record MinimumPlanVersionReviewAdjuster(double minimum) implements PlanVersionReviewAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PlanVersionReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
