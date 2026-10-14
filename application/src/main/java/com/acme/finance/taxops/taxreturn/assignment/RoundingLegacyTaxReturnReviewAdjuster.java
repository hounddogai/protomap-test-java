package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyTaxReturnReviewAdjuster(double step) implements LegacyTaxReturnReviewFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyTaxReturnReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
