package com.acme.finance.closeops.periodclose.allocation;

import java.util.Map;

public record ChannelWeightedPeriodCloseAllocationAdjuster(
        Map<String, Double> factors) implements WeightedPeriodCloseAllocationFactor {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(WeightedPeriodCloseAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
