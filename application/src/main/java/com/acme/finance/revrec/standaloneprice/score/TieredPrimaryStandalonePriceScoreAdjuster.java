package com.acme.finance.revrec.standaloneprice.score;

import java.util.List;

public record TieredPrimaryStandalonePriceScoreAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryStandalonePriceScoreStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryStandalonePriceScore item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
