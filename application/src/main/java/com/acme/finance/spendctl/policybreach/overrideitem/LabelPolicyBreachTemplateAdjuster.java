package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.Map;

public record LabelPolicyBreachTemplateAdjuster(Map<String, Double> factors) implements PolicyBreachTemplateFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PolicyBreachTemplate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
