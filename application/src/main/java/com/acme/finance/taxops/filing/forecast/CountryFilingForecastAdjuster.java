package com.acme.finance.taxops.filing.forecast;

import java.util.Map;

public record CountryFilingForecastAdjuster(Map<String, Double> factors) implements FilingForecastAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(FilingForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
