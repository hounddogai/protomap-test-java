package com.acme.finance.regreport.template.profile;

import java.util.Map;

public record LabelTemplateRollupAdjuster(Map<String, Double> factors) implements TemplateRollupModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(TemplateRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
