package com.acme.finance.regreport.template.profile;

import java.util.Map;

public record TitleTemplateProfileAdjuster(Map<String, Double> factors) implements TemplateProfileStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(TemplateProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
