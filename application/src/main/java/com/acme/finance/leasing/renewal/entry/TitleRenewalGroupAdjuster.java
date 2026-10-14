package com.acme.finance.leasing.renewal.entry;

import java.util.Map;

public record TitleRenewalGroupAdjuster(Map<String, Double> factors) implements RenewalGroupAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(RenewalGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
