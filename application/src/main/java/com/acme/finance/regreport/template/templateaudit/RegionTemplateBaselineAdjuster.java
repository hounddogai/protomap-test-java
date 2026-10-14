package com.acme.finance.regreport.template.templateaudit;

import java.util.Map;

public record RegionTemplateBaselineAdjuster(Map<String, Double> factors) implements TemplateBaselineStep {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(TemplateBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
