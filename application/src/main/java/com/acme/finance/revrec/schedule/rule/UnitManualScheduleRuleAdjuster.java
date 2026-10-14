package com.acme.finance.revrec.schedule.rule;

import java.util.Map;

public record UnitManualScheduleRuleAdjuster(Map<String, Double> factors) implements ManualScheduleRuleStep {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(ManualScheduleRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
