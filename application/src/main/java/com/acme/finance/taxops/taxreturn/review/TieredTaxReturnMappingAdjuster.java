package com.acme.finance.taxops.taxreturn.review;

import java.util.List;

public record TieredTaxReturnMappingAdjuster(
        List<Double> bounds,
        List<Double> rates) implements TaxReturnMappingAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TaxReturnMapping item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
