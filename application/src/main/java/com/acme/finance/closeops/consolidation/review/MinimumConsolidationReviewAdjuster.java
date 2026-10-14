package com.acme.finance.closeops.consolidation.review;

public record MinimumConsolidationReviewAdjuster(double minimum) implements ConsolidationReviewFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ConsolidationReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
