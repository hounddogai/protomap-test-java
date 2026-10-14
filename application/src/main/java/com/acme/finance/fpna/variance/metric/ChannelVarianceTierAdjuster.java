package com.acme.finance.fpna.variance.metric;

import java.util.Map;

public record ChannelVarianceTierAdjuster(Map<String, Double> factors) implements VarianceTierFactor {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(VarianceTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
