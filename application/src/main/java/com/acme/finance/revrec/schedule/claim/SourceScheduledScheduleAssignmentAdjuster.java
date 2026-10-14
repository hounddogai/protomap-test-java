package com.acme.finance.revrec.schedule.claim;

import java.util.Map;

public record SourceScheduledScheduleAssignmentAdjuster(
        Map<String, Double> factors) implements ScheduledScheduleAssignmentModifier {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(ScheduledScheduleAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
