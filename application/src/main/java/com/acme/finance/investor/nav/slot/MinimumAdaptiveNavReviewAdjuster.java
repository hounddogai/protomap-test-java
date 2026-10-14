package com.acme.finance.investor.nav.slot;

public record MinimumAdaptiveNavReviewAdjuster(double minimum) implements AdaptiveNavReviewStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveNavReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
