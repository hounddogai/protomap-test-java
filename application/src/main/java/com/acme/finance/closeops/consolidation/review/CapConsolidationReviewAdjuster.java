package com.acme.finance.closeops.consolidation.review;

public record CapConsolidationReviewAdjuster(double cap) implements ConsolidationReviewFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ConsolidationReview item, double value) {
        return Math.min(value, cap);
    }
}
