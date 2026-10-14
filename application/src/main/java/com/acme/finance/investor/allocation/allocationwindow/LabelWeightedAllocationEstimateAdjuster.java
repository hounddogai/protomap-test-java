package com.acme.finance.investor.allocation.allocationwindow;

import java.util.Map;

public record LabelWeightedAllocationEstimateAdjuster(
        Map<String, Double> factors) implements WeightedAllocationEstimateModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(WeightedAllocationEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
