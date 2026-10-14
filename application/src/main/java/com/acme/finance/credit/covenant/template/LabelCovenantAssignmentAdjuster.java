package com.acme.finance.credit.covenant.template;

import java.util.Map;

public record LabelCovenantAssignmentAdjuster(Map<String, Double> factors) implements CovenantAssignmentAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(CovenantAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
