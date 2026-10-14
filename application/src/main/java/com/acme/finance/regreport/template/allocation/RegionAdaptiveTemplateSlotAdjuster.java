package com.acme.finance.regreport.template.allocation;

import java.util.Map;

public record RegionAdaptiveTemplateSlotAdjuster(Map<String, Double> factors) implements AdaptiveTemplateSlotAdjuster {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(AdaptiveTemplateSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
