package com.acme.finance.investor.distribution.claim;

import java.util.Map;

public record ChannelDistributionOverrideAdjuster(Map<String, Double> factors) implements DistributionOverrideStep {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(DistributionOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
