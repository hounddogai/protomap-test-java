package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.List;

public record TieredForecastNoticeAdjuster(List<Double> bounds, List<Double> rates) implements ForecastNoticeFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ForecastNotice item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
