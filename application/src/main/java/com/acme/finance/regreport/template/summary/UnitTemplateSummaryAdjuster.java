package com.acme.finance.regreport.template.summary;

import java.util.Map;

public record UnitTemplateSummaryAdjuster(Map<String, Double> factors) implements TemplateSummaryStep {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(TemplateSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
