package com.acme.finance.revrec.standaloneprice.window;

import java.util.Map;

public record RegionStandalonePriceReviewAdjuster(Map<String, Double> factors) implements StandalonePriceReviewFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(StandalonePriceReview item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
