package com.acme.finance.closeops.accrual.notice;

import java.util.Map;

public record NameAccrualAdjustmentAdjuster(Map<String, Double> factors) implements AccrualAdjustmentModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(AccrualAdjustment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
