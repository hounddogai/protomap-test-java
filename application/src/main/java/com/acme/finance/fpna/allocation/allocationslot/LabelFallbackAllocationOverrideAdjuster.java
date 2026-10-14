package com.acme.finance.fpna.allocation.allocationslot;

import java.util.Map;

public record LabelFallbackAllocationOverrideAdjuster(
        Map<String, Double> factors) implements FallbackAllocationOverrideModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(FallbackAllocationOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
