package com.acme.finance.taxops.filing.filingforecast;

import java.util.Map;

public record RegionPendingFilingForecastAdjuster(
        Map<String, Double> factors) implements PendingFilingForecastModifier {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(PendingFilingForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
