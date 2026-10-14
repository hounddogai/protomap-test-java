package com.acme.finance.taxops.nexus.template;

import java.util.Map;

public record LabelNexusMetricAdjuster(Map<String, Double> factors) implements NexusMetricStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(NexusMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
