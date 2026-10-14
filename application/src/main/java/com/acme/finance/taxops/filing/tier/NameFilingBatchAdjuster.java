package com.acme.finance.taxops.filing.tier;

import java.util.Map;

public record NameFilingBatchAdjuster(Map<String, Double> factors) implements FilingBatchFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(FilingBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
