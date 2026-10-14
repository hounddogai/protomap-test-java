package com.acme.finance.regreport.template.templateaudit;

import java.util.Map;

public record TitleTemplateSlotAdjuster(Map<String, Double> factors) implements TemplateSlotStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(TemplateSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
