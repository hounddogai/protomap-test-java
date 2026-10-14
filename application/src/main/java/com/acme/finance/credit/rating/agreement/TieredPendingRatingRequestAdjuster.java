package com.acme.finance.credit.rating.agreement;

import java.util.List;

public record TieredPendingRatingRequestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PendingRatingRequestAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PendingRatingRequest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
