package com.acme.finance.taxops.filing.adjustment;

import java.util.Map;

public record NameFilingAdjustmentAdjuster(Map<String, Double> factors) implements FilingAdjustmentModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(FilingAdjustment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
