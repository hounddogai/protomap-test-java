package com.acme.finance.revrec.standaloneprice.ledger;

import java.util.List;

public record TieredStandalonePriceOverrideAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StandalonePriceOverrideFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StandalonePriceOverride item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
