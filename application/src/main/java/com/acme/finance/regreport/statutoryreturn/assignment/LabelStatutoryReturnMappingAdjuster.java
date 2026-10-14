package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.Map;

public record LabelStatutoryReturnMappingAdjuster(
        Map<String, Double> factors) implements StatutoryReturnMappingModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(StatutoryReturnMapping item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
