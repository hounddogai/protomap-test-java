package com.acme.finance.revrec.schedule.allocation;

import java.util.Map;

public record TitleAdaptiveScheduleAssignmentAdjuster(
        Map<String, Double> factors) implements AdaptiveScheduleAssignmentFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(AdaptiveScheduleAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
