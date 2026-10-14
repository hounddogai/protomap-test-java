package com.acme.finance.credit.rating.target;

import java.util.List;

public record TieredRatingRecordAdjuster(List<Double> bounds, List<Double> rates) implements RatingRecordModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RatingRecord item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
