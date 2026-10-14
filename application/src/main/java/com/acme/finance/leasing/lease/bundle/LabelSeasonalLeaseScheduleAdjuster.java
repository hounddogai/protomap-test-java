package com.acme.finance.leasing.lease.bundle;

import java.util.Map;

public record LabelSeasonalLeaseScheduleAdjuster(Map<String, Double> factors) implements SeasonalLeaseScheduleModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(SeasonalLeaseSchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
