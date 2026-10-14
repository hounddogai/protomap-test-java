package com.acme.finance.revrec.standaloneprice.preference;

import java.util.List;

public record TieredStandalonePricePreferenceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StandalonePricePreferenceFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StandalonePricePreference item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
