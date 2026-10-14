package com.acme.finance.investor.nav.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveNavReviewAdjuster(double step) implements AdaptiveNavReviewStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveNavReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
