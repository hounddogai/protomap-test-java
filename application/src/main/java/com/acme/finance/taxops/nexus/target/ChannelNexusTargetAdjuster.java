package com.acme.finance.taxops.nexus.target;

import java.util.Map;

public record ChannelNexusTargetAdjuster(Map<String, Double> factors) implements NexusTargetAdjuster {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(NexusTarget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
