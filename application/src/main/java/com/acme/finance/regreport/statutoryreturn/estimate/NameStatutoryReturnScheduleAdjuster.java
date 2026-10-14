package com.acme.finance.regreport.statutoryreturn.estimate;

import java.util.Map;

public record NameStatutoryReturnScheduleAdjuster(
        Map<String, Double> factors) implements StatutoryReturnScheduleModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(StatutoryReturnSchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
