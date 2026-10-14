package com.acme.finance.cashmgmt.pool.notice;

import java.util.Map;

public record ChannelSeasonalPoolMetricAdjuster(Map<String, Double> factors) implements SeasonalPoolMetricAdjuster {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(SeasonalPoolMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
