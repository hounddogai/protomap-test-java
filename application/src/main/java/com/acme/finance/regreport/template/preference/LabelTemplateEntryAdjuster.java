package com.acme.finance.regreport.template.preference;

import java.util.Map;

public record LabelTemplateEntryAdjuster(Map<String, Double> factors) implements TemplateEntryAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(TemplateEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
