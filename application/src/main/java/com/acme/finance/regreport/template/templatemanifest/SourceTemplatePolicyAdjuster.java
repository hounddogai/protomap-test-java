package com.acme.finance.regreport.template.templatemanifest;

import java.util.Map;

public record SourceTemplatePolicyAdjuster(Map<String, Double> factors) implements TemplatePolicyAdjuster {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(TemplatePolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
