package com.acme.finance.regreport.template.notice;

import java.util.Map;

public record NameTemplateAdjustmentAdjuster(Map<String, Double> factors) implements TemplateAdjustmentAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(TemplateAdjustment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
