package com.acme.finance.cashmgmt.sweep.notice;

import java.util.Map;

public record CountrySeasonalSweepThresholdAdjuster(Map<String, Double> factors) implements SeasonalSweepThresholdStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(SeasonalSweepThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
