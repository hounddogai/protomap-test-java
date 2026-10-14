package com.acme.finance.taxops.taxreturn.assignment;

public record PercentLegacyTaxReturnReviewAdjuster(double percent) implements LegacyTaxReturnReviewFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyTaxReturnReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
