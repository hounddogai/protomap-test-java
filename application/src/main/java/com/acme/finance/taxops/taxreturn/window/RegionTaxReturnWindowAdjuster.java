package com.acme.finance.taxops.taxreturn.window;

import java.util.Map;

public record RegionTaxReturnWindowAdjuster(Map<String, Double> factors) implements TaxReturnWindowFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(TaxReturnWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
