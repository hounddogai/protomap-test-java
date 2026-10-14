package com.acme.finance.regreport.template.allocation;

import java.util.Map;

public record TitleTemplateAllocationAdjuster(Map<String, Double> factors) implements TemplateAllocationAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(TemplateAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
