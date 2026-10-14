package com.acme.finance.credit.covenant.template;

import java.util.Map;

public record CategoryCovenantTemplateAdjuster(Map<String, Double> factors) implements CovenantTemplateFactor {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(CovenantTemplate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
