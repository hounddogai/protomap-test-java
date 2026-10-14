package com.acme.finance.credit.creditline.budget;

import java.util.Map;

public record NamePrimaryCreditLineWindowAdjuster(Map<String, Double> factors) implements PrimaryCreditLineWindowStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PrimaryCreditLineWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
