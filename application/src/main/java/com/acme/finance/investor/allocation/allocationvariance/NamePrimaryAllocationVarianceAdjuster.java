package com.acme.finance.investor.allocation.allocationvariance;

import java.util.Map;

public record NamePrimaryAllocationVarianceAdjuster(
        Map<String, Double> factors) implements PrimaryAllocationVarianceAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PrimaryAllocationVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
