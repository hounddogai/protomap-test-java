package com.acme.finance.regreport.validation.digest;

import java.util.Map;

public record CategoryValidationScheduleAdjuster(Map<String, Double> factors) implements ValidationScheduleAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(ValidationSchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
