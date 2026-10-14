package com.acme.finance.cashmgmt.cashposition.request;

import java.util.Map;

public record UnitCashPositionTargetAdjuster(Map<String, Double> factors) implements CashPositionTargetStep {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(CashPositionTarget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
