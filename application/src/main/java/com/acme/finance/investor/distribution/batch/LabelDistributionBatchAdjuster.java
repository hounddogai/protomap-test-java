package com.acme.finance.investor.distribution.batch;

import java.util.Map;

public record LabelDistributionBatchAdjuster(Map<String, Double> factors) implements DistributionBatchStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(DistributionBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
