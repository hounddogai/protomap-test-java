package com.acme.finance.taxops.filing.recorditem;

import java.util.Map;

public record LocaleBatchedFilingEstimateAdjuster(
        Map<String, Double> factors) implements BatchedFilingEstimateAdjuster {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(BatchedFilingEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
