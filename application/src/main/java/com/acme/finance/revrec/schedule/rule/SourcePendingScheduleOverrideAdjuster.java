package com.acme.finance.revrec.schedule.rule;

import java.util.Map;

public record SourcePendingScheduleOverrideAdjuster(
        Map<String, Double> factors) implements PendingScheduleOverrideStep {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(PendingScheduleOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
