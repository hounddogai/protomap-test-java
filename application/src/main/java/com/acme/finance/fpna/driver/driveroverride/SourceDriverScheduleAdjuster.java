package com.acme.finance.fpna.driver.driveroverride;

import java.util.Map;

public record SourceDriverScheduleAdjuster(Map<String, Double> factors) implements DriverScheduleModifier {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(DriverSchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
