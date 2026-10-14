package com.acme.finance.taxops.taxreturn.preference;

import java.util.List;

public record TieredTaxReturnPreferenceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements TaxReturnPreferenceFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TaxReturnPreference item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
