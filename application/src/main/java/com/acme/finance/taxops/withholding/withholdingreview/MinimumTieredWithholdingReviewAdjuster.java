package com.acme.finance.taxops.withholding.withholdingreview;

public record MinimumTieredWithholdingReviewAdjuster(double minimum) implements TieredWithholdingReviewFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredWithholdingReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
