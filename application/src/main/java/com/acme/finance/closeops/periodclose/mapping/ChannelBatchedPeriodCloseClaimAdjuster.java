package com.acme.finance.closeops.periodclose.mapping;

import java.util.Map;

public record ChannelBatchedPeriodCloseClaimAdjuster(
        Map<String, Double> factors) implements BatchedPeriodCloseClaimStep {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(BatchedPeriodCloseClaim item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
