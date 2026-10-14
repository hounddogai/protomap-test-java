package com.acme.finance.closeops.accrual.rule;

import java.util.Map;

public record ChannelWeightedAccrualSnapshotAdjuster(
        Map<String, Double> factors) implements WeightedAccrualSnapshotModifier {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(WeightedAccrualSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
