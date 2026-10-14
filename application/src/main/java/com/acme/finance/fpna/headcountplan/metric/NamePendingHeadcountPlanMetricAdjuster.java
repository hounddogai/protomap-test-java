package com.acme.finance.fpna.headcountplan.metric;

import java.util.Map;

public record NamePendingHeadcountPlanMetricAdjuster(
        Map<String, Double> factors) implements PendingHeadcountPlanMetricFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PendingHeadcountPlanMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
