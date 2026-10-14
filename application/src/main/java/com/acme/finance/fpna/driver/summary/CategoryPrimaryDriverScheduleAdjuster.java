package com.acme.finance.fpna.driver.summary;

import java.util.Map;

public record CategoryPrimaryDriverScheduleAdjuster(
        Map<String, Double> factors) implements PrimaryDriverScheduleAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(PrimaryDriverSchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
