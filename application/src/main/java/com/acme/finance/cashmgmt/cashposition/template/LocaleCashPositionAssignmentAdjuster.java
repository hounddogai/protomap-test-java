package com.acme.finance.cashmgmt.cashposition.template;

import java.util.Map;

public record LocaleCashPositionAssignmentAdjuster(Map<String, Double> factors) implements CashPositionAssignmentStep {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(CashPositionAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
