package com.acme.finance.closeops.periodclose.rule;

import java.util.Map;

public record LabelPeriodCloseAssignmentAdjuster(Map<String, Double> factors) implements PeriodCloseAssignmentModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PeriodCloseAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
