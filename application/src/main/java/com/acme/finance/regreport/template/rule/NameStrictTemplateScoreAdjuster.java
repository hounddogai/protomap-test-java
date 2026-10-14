package com.acme.finance.regreport.template.rule;

import java.util.Map;

public record NameStrictTemplateScoreAdjuster(Map<String, Double> factors) implements StrictTemplateScoreModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(StrictTemplateScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
