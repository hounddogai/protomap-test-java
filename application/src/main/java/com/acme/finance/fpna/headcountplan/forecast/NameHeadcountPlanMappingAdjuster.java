package com.acme.finance.fpna.headcountplan.forecast;

import java.util.Map;

public record NameHeadcountPlanMappingAdjuster(Map<String, Double> factors) implements HeadcountPlanMappingStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(HeadcountPlanMapping item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
