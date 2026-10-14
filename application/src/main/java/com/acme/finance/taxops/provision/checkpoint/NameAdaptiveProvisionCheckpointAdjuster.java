package com.acme.finance.taxops.provision.checkpoint;

import java.util.Map;

public record NameAdaptiveProvisionCheckpointAdjuster(
        Map<String, Double> factors) implements AdaptiveProvisionCheckpointAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(AdaptiveProvisionCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
