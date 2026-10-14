package com.acme.finance.taxops.taxreturn.group;

import java.util.List;

public record TieredTaxReturnGroupAdjuster(List<Double> bounds, List<Double> rates) implements TaxReturnGroupStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TaxReturnGroup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
