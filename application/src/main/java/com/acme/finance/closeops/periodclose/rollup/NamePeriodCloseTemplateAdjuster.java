package com.acme.finance.closeops.periodclose.rollup;

import java.util.Map;

public record NamePeriodCloseTemplateAdjuster(Map<String, Double> factors) implements PeriodCloseTemplateFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PeriodCloseTemplate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
