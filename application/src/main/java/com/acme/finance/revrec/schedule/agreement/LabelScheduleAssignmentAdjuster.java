package com.acme.finance.revrec.schedule.agreement;

import java.util.Map;

public record LabelScheduleAssignmentAdjuster(Map<String, Double> factors) implements ScheduleAssignmentModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ScheduleAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
