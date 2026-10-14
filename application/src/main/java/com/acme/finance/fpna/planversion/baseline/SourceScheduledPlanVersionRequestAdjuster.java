package com.acme.finance.fpna.planversion.baseline;

import java.util.Map;

public record SourceScheduledPlanVersionRequestAdjuster(
        Map<String, Double> factors) implements ScheduledPlanVersionRequestFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(ScheduledPlanVersionRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
