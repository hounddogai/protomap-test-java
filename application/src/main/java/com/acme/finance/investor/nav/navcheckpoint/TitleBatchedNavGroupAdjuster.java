package com.acme.finance.investor.nav.navcheckpoint;

import java.util.Map;

public record TitleBatchedNavGroupAdjuster(Map<String, Double> factors) implements BatchedNavGroupFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(BatchedNavGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
