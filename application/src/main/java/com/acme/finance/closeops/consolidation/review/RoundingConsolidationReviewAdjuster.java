package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingConsolidationReviewAdjuster(double step) implements ConsolidationReviewFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ConsolidationReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
