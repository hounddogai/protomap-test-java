package com.acme.finance.leasing.amortization.group;

import java.util.Map;

public record SegmentAmortizationTierAdjuster(Map<String, Double> factors) implements AmortizationTierFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(AmortizationTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
