package com.acme.finance.revrec.deferral.review;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDeferralReviewAdjuster(double step) implements DeferralReviewAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DeferralReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
