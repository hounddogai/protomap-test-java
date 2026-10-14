package com.acme.finance.investor.nav.overrideitem;

import java.util.Map;

public record RegionNavOverrideAdjuster(Map<String, Double> factors) implements NavOverrideFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(NavOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
