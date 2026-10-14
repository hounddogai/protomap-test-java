package com.acme.finance.investor.distribution.mapping;

import java.util.Map;

public record SourceStrictDistributionSummaryAdjuster(
        Map<String, Double> factors) implements StrictDistributionSummaryStep {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(StrictDistributionSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
