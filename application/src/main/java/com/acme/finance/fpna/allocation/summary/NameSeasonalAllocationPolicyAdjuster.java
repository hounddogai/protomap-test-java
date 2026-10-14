package com.acme.finance.fpna.allocation.summary;

import java.util.Map;

public record NameSeasonalAllocationPolicyAdjuster(
        Map<String, Double> factors) implements SeasonalAllocationPolicyFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(SeasonalAllocationPolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
