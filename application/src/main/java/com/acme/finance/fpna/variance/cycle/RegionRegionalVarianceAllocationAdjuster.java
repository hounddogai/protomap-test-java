package com.acme.finance.fpna.variance.cycle;

import java.util.Map;

public record RegionRegionalVarianceAllocationAdjuster(
        Map<String, Double> factors) implements RegionalVarianceAllocationModifier {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(RegionalVarianceAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
