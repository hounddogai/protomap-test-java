package com.acme.finance.investor.nav.review;

import java.util.Map;

public record CategoryNavManifestAdjuster(Map<String, Double> factors) implements NavManifestModifier {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(NavManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
