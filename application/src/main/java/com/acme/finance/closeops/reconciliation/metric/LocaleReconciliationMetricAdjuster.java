package com.acme.finance.closeops.reconciliation.metric;

import java.util.Map;

public record LocaleReconciliationMetricAdjuster(Map<String, Double> factors) implements ReconciliationMetricStep {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(ReconciliationMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
