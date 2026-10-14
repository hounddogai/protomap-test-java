package com.acme.finance.taxops.taxreturn.score;

import java.util.Map;

public record LabelTaxReturnThresholdAdjuster(Map<String, Double> factors) implements TaxReturnThresholdAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(TaxReturnThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
