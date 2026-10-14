package com.acme.finance.taxops.taxreturn.assignment;

import java.util.List;

public record TieredLegacyTaxReturnReviewAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LegacyTaxReturnReviewFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LegacyTaxReturnReview item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
