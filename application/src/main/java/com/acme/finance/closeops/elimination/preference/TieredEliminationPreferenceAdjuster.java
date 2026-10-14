package com.acme.finance.closeops.elimination.preference;

import java.util.List;

public record TieredEliminationPreferenceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements EliminationPreferenceFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(EliminationPreference item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
