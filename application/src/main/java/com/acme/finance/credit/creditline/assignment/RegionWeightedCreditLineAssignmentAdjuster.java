package com.acme.finance.credit.creditline.assignment;

import java.util.Map;

public record RegionWeightedCreditLineAssignmentAdjuster(
        Map<String, Double> factors) implements WeightedCreditLineAssignmentStep {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(WeightedCreditLineAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
