package com.acme.finance.regreport.validation.digest;

import java.util.Map;

public record LabelRollingValidationSegmentAdjuster(
        Map<String, Double> factors) implements RollingValidationSegmentStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(RollingValidationSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
