package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.Map;

public record SegmentSpendLimitSnapshotAdjuster(Map<String, Double> factors) implements SpendLimitSnapshotAdjuster {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(SpendLimitSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
