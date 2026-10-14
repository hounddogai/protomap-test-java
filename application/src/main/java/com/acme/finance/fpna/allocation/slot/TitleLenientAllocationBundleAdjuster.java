package com.acme.finance.fpna.allocation.slot;

import java.util.Map;

public record TitleLenientAllocationBundleAdjuster(Map<String, Double> factors) implements LenientAllocationBundleStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(LenientAllocationBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
