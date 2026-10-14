package com.acme.finance.regreport.template.preference;

import java.util.Map;

public record NameTemplateThresholdAdjuster(Map<String, Double> factors) implements TemplateThresholdFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(TemplateThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
