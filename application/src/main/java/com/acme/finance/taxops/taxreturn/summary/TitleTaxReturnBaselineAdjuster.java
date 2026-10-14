package com.acme.finance.taxops.taxreturn.summary;

import java.util.Map;

public record TitleTaxReturnBaselineAdjuster(Map<String, Double> factors) implements TaxReturnBaselineStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(TaxReturnBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
