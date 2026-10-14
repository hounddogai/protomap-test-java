package com.acme.finance.regreport.template.rule;

import java.util.Map;

public record SourceTemplateRuleAdjuster(Map<String, Double> factors) implements TemplateRuleModifier {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(TemplateRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
