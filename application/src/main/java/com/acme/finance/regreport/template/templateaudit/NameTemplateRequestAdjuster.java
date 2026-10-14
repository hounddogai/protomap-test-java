package com.acme.finance.regreport.template.templateaudit;

import java.util.Map;

public record NameTemplateRequestAdjuster(Map<String, Double> factors) implements TemplateRequestFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(TemplateRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
