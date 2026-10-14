package com.acme.finance.regreport.validation.proposal;

import java.util.Map;

public record CategoryScheduledValidationPlanAdjuster(
        Map<String, Double> factors) implements ScheduledValidationPlanStep {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(ScheduledValidationPlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
