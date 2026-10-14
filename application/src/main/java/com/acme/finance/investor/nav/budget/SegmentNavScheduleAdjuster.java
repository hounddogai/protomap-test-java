package com.acme.finance.investor.nav.budget;

import java.util.Map;

public record SegmentNavScheduleAdjuster(Map<String, Double> factors) implements NavScheduleAdjuster {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(NavSchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
