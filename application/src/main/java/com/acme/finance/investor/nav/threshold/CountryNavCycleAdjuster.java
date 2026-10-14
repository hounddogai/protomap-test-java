package com.acme.finance.investor.nav.threshold;

import java.util.Map;

public record CountryNavCycleAdjuster(Map<String, Double> factors) implements NavCycleAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(NavCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
