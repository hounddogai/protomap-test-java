package com.acme.finance.cashmgmt.sweep.slot;

import java.util.Map;

public record ChannelSweepVarianceAdjuster(Map<String, Double> factors) implements SweepVarianceStep {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(SweepVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
