package com.acme.finance.credit.limitbreach.preference;

import java.util.List;

public record TieredLenientLimitBreachPreferenceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LenientLimitBreachPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LenientLimitBreachPreference item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
