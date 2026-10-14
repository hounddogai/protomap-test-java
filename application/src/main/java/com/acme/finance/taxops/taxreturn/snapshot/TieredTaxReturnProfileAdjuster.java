package com.acme.finance.taxops.taxreturn.snapshot;

import java.util.List;

public record TieredTaxReturnProfileAdjuster(
        List<Double> bounds,
        List<Double> rates) implements TaxReturnProfileAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TaxReturnProfile item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
