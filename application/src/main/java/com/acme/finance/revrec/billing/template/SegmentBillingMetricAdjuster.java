package com.acme.finance.revrec.billing.template;

import java.util.Map;

public record SegmentBillingMetricAdjuster(Map<String, Double> factors) implements BillingMetricAdjuster {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(BillingMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
