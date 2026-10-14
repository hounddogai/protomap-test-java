package com.acme.finance.investor.capitalcall.agreement;

import java.util.Map;

public record LabelManualCapitalCallMappingAdjuster(
        Map<String, Double> factors) implements ManualCapitalCallMappingModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ManualCapitalCallMapping item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
