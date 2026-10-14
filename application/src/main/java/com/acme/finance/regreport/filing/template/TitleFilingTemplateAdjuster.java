package com.acme.finance.regreport.filing.template;

import java.util.Map;

public record TitleFilingTemplateAdjuster(Map<String, Double> factors) implements FilingTemplateFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(FilingTemplate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
