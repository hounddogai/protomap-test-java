package com.acme.finance.taxops.nexus.schedule;

import java.util.Map;

public record UnitFallbackNexusScheduleAdjuster(Map<String, Double> factors) implements FallbackNexusScheduleFactor {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(FallbackNexusSchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
