package com.acme.finance.fpna.variance.metric;

import java.util.Map;

public record CountryVarianceAllocationAdjuster(Map<String, Double> factors) implements VarianceAllocationModifier {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(VarianceAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
