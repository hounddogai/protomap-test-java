package com.acme.finance.investor.fund.assignment;

import java.util.Map;

public record CategoryBatchedFundMetricAdjuster(Map<String, Double> factors) implements BatchedFundMetricFactor {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(BatchedFundMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
