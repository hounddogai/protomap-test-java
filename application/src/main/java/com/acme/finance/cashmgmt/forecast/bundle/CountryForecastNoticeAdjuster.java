package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.Map;

public record CountryForecastNoticeAdjuster(Map<String, Double> factors) implements ForecastNoticeFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(ForecastNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
