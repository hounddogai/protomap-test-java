package com.acme.finance.regreport.filing.tier;

import java.util.Map;

public record TitleTieredFilingTierAdjuster(Map<String, Double> factors) implements TieredFilingTierAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(TieredFilingTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
