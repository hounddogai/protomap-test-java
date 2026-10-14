package com.acme.finance.taxops.withholding.baseline;

import java.util.Map;

public record NameWithholdingMetricAdjuster(Map<String, Double> factors) implements WithholdingMetricStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(WithholdingMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
