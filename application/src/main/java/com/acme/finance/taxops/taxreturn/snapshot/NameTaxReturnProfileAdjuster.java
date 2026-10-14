package com.acme.finance.taxops.taxreturn.snapshot;

import java.util.Map;

public record NameTaxReturnProfileAdjuster(Map<String, Double> factors) implements TaxReturnProfileAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(TaxReturnProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
