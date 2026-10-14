package com.acme.finance.regreport.filing.baseline;

import java.util.Map;

public record NameFallbackFilingScheduleAdjuster(
        Map<String, Double> factors) implements FallbackFilingScheduleModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(FallbackFilingSchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
