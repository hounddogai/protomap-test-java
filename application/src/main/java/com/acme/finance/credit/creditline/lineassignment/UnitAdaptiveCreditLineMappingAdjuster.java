package com.acme.finance.credit.creditline.lineassignment;

import java.util.Map;

public record UnitAdaptiveCreditLineMappingAdjuster(
        Map<String, Double> factors) implements AdaptiveCreditLineMappingModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(AdaptiveCreditLineMapping item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
