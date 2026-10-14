package com.acme.finance.fpna.driver.ledger;

import java.util.List;

public record TieredDefaultDriverTierAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DefaultDriverTierStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DefaultDriverTier item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
