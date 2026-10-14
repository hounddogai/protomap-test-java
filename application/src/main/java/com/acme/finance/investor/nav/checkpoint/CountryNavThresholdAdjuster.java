package com.acme.finance.investor.nav.checkpoint;

import java.util.Map;

public record CountryNavThresholdAdjuster(Map<String, Double> factors) implements NavThresholdStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(NavThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
