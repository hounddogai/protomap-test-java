package com.acme.finance.cashmgmt.forecast.slot;

import java.util.Map;

public record ChannelForecastScheduleAdjuster(Map<String, Double> factors) implements ForecastScheduleFactor {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(ForecastSchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
