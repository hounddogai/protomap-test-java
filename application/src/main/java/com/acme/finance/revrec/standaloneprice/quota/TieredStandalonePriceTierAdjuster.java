package com.acme.finance.revrec.standaloneprice.quota;

import java.util.List;

public record TieredStandalonePriceTierAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StandalonePriceTierFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StandalonePriceTier item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
