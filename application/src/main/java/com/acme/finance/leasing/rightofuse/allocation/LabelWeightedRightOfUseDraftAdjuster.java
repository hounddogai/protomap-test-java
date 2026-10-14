package com.acme.finance.leasing.rightofuse.allocation;

import java.util.Map;

public record LabelWeightedRightOfUseDraftAdjuster(
        Map<String, Double> factors) implements WeightedRightOfUseDraftFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(WeightedRightOfUseDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
