package com.acme.finance.fpna.scenario.scenariobundle;

import java.util.Map;

public record ChannelRegionalScenarioBatchAdjuster(Map<String, Double> factors) implements RegionalScenarioBatchFactor {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(RegionalScenarioBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
