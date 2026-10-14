package com.acme.finance.leasing.rightofuse.plan;

import java.util.Map;

public record ChannelPrimaryRightOfUseOverrideAdjuster(
        Map<String, Double> factors) implements PrimaryRightOfUseOverrideStep {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(PrimaryRightOfUseOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
