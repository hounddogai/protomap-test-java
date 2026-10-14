package com.acme.finance.taxops.taxlot.review;

import java.util.List;

public record TieredPendingTaxLotReviewAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PendingTaxLotReviewFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PendingTaxLotReview item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
