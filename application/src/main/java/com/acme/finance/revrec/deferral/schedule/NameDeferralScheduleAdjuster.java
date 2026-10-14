package com.acme.finance.revrec.deferral.schedule;

import java.util.Map;

public record NameDeferralScheduleAdjuster(Map<String, Double> factors) implements DeferralScheduleStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(DeferralSchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
