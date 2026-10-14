package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.List;

public record TieredRollingStandalonePriceScoreAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RollingStandalonePriceScoreAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RollingStandalonePriceScore item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
