package com.acme.finance.taxops.filing.allocation;

import java.util.Map;

public record CategoryStrictFilingForecastAdjuster(Map<String, Double> factors) implements StrictFilingForecastStep {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(StrictFilingForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
