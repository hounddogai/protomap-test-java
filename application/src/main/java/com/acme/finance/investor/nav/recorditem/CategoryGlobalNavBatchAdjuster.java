package com.acme.finance.investor.nav.recorditem;

import java.util.Map;

public record CategoryGlobalNavBatchAdjuster(Map<String, Double> factors) implements GlobalNavBatchAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(GlobalNavBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
