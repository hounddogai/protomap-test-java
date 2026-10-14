package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.List;

public record TieredRegionalTaxReturnProfileAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RegionalTaxReturnProfileFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RegionalTaxReturnProfile item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
