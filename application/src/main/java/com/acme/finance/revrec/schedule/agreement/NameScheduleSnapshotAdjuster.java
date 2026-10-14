package com.acme.finance.revrec.schedule.agreement;

import java.util.Map;

public record NameScheduleSnapshotAdjuster(Map<String, Double> factors) implements ScheduleSnapshotStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(ScheduleSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
