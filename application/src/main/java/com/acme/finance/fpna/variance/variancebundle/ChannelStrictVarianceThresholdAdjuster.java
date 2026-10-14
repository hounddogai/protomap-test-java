package com.acme.finance.fpna.variance.variancebundle;

import java.util.Map;

public record ChannelStrictVarianceThresholdAdjuster(
        Map<String, Double> factors) implements StrictVarianceThresholdAdjuster {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(StrictVarianceThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
