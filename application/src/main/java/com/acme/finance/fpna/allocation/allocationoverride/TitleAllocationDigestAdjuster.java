package com.acme.finance.fpna.allocation.allocationoverride;

import java.util.Map;

public record TitleAllocationDigestAdjuster(Map<String, Double> factors) implements AllocationDigestModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(AllocationDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
