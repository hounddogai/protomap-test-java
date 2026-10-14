package com.acme.finance.leasing.renewal.group;

import java.util.Map;

public record TitleTieredRenewalGroupAdjuster(Map<String, Double> factors) implements TieredRenewalGroupModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(TieredRenewalGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
