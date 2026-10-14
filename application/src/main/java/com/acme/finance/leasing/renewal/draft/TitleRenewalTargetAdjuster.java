package com.acme.finance.leasing.renewal.draft;

import java.util.Map;

public record TitleRenewalTargetAdjuster(Map<String, Double> factors) implements RenewalTargetFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(RenewalTarget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
