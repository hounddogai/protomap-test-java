package com.acme.finance.credit.rating.audit;

import java.util.List;

public record TieredRatingReviewAdjuster(List<Double> bounds, List<Double> rates) implements RatingReviewModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RatingReview item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
