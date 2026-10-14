package com.acme.finance.regreport.validation.milestone;

import java.util.Map;

public record NameValidationMilestoneAdjuster(Map<String, Double> factors) implements ValidationMilestoneModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(ValidationMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
