package com.acme.finance.credit.covenant.covenantrecord;

import java.util.Map;

public record NameCovenantAdjustmentAdjuster(Map<String, Double> factors) implements CovenantAdjustmentModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(CovenantAdjustment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
