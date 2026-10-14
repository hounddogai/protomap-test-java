package com.acme.finance.fpna.headcountplan.target;

import java.util.Map;

public record SegmentScheduledHeadcountPlanMetricAdjuster(
        Map<String, Double> factors) implements ScheduledHeadcountPlanMetricAdjuster {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(ScheduledHeadcountPlanMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
