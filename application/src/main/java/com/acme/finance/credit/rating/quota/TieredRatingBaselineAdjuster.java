package com.acme.finance.credit.rating.quota;

import java.util.List;

public record TieredRatingBaselineAdjuster(List<Double> bounds, List<Double> rates) implements RatingBaselineModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RatingBaseline item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
