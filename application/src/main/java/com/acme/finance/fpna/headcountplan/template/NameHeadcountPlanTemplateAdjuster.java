package com.acme.finance.fpna.headcountplan.template;

import java.util.Map;

public record NameHeadcountPlanTemplateAdjuster(Map<String, Double> factors) implements HeadcountPlanTemplateAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(HeadcountPlanTemplate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
