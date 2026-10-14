package com.acme.finance.taxops.filing.filingmanifest;

import java.util.Map;

public record SourceGlobalFilingBatchAdjuster(Map<String, Double> factors) implements GlobalFilingBatchFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(GlobalFilingBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
