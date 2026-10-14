package com.acme.finance.investor.capitalcall.tier;

import java.util.Map;

public record RegionCapitalCallForecastAdjuster(Map<String, Double> factors) implements CapitalCallForecastAdjuster {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(CapitalCallForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
