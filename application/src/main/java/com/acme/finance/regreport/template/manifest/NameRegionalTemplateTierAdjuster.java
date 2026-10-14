package com.acme.finance.regreport.template.manifest;

import java.util.Map;

public record NameRegionalTemplateTierAdjuster(Map<String, Double> factors) implements RegionalTemplateTierAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(RegionalTemplateTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
