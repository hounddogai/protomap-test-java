package com.acme.finance.investor.nav.window;

import java.util.Map;

public record TitleNavDigestAdjuster(Map<String, Double> factors) implements NavDigestStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(NavDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
