package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.Map;

public record TitleStatutoryReturnAssignmentAdjuster(
        Map<String, Double> factors) implements StatutoryReturnAssignmentStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(StatutoryReturnAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
