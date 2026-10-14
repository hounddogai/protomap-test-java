package com.acme.finance.closeops.accrual.accrualassignment;

import java.util.Map;

public record NameAccrualTemplateAdjuster(Map<String, Double> factors) implements AccrualTemplateModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(AccrualTemplate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
