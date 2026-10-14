package com.acme.finance.credit.creditline.milestone;

import java.util.List;

public record TieredCreditLineReviewAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CreditLineReviewModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CreditLineReview item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
