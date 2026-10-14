package com.acme.finance.leasing.lease.leaserollup;

import java.util.Map;

public record ChannelLeaseCycleAdjuster(Map<String, Double> factors) implements LeaseCycleModifier {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(LeaseCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
