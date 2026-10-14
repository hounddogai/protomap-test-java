package com.acme.finance.investor.distribution.adjustment;

import java.util.Map;

public record ChannelDistributionTierAdjuster(Map<String, Double> factors) implements DistributionTierStep {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(DistributionTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
