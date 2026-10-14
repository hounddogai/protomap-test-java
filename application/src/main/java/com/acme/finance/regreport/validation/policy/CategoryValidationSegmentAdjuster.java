package com.acme.finance.regreport.validation.policy;

import java.util.Map;

public record CategoryValidationSegmentAdjuster(Map<String, Double> factors) implements ValidationSegmentStep {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(ValidationSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
