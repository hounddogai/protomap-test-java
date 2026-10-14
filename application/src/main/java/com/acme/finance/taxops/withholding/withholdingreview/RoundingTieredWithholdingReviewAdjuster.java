package com.acme.finance.taxops.withholding.withholdingreview;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredWithholdingReviewAdjuster(double step) implements TieredWithholdingReviewFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredWithholdingReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
