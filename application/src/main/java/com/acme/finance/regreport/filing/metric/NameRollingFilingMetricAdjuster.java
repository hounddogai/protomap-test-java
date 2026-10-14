package com.acme.finance.regreport.filing.metric;

import java.util.Map;

public record NameRollingFilingMetricAdjuster(Map<String, Double> factors) implements RollingFilingMetricAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(RollingFilingMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
