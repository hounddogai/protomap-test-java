package com.acme.finance.revrec.schedule.slot;

import java.util.Map;

public record TitleScheduleRuleAdjuster(Map<String, Double> factors) implements ScheduleRuleModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ScheduleRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
