package com.acme.finance.investor.nav.navoverride;

import java.util.Map;

public record TitleSeasonalNavMappingAdjuster(Map<String, Double> factors) implements SeasonalNavMappingAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(SeasonalNavMapping item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
