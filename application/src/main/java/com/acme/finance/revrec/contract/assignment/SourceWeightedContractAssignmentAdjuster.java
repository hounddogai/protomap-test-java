package com.acme.finance.revrec.contract.assignment;

import java.util.Map;

public record SourceWeightedContractAssignmentAdjuster(
        Map<String, Double> factors) implements WeightedContractAssignmentModifier {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(WeightedContractAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
