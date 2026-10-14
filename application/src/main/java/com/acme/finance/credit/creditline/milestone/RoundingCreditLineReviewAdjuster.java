package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCreditLineReviewAdjuster(double step) implements CreditLineReviewModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CreditLineReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
