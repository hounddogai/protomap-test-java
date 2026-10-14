package com.acme.finance.regreport.validation.mapping;

import java.util.Map;

public record UnitRegionalValidationSegmentAdjuster(
        Map<String, Double> factors) implements RegionalValidationSegmentModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(RegionalValidationSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
