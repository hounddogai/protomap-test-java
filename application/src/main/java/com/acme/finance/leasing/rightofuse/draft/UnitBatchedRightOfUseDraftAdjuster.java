package com.acme.finance.leasing.rightofuse.draft;

import java.util.Map;

public record UnitBatchedRightOfUseDraftAdjuster(
        Map<String, Double> factors) implements BatchedRightOfUseDraftAdjuster {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(BatchedRightOfUseDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
