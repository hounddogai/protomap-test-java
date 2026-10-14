package com.acme.finance.regreport.template.assignment;

import java.util.Map;

public record LocaleTemplateAssignmentAdjuster(Map<String, Double> factors) implements TemplateAssignmentFactor {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(TemplateAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
