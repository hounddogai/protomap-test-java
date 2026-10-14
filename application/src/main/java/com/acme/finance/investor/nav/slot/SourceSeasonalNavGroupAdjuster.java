package com.acme.finance.investor.nav.slot;

import java.util.Map;

public record SourceSeasonalNavGroupAdjuster(Map<String, Double> factors) implements SeasonalNavGroupFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(SeasonalNavGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
