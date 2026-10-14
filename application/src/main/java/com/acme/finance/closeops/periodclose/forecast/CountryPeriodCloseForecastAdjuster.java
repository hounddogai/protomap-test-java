package com.acme.finance.closeops.periodclose.forecast;

import java.util.Map;

public record CountryPeriodCloseForecastAdjuster(Map<String, Double> factors) implements PeriodCloseForecastAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(PeriodCloseForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
