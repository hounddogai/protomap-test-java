package com.acme.finance.taxops.provision.metric;

import java.util.Map;

public record NamePendingProvisionMetricAdjuster(Map<String, Double> factors) implements PendingProvisionMetricStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PendingProvisionMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
