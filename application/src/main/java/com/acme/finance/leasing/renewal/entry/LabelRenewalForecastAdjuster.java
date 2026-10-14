package com.acme.finance.leasing.renewal.entry;

import java.util.Map;

public record LabelRenewalForecastAdjuster(Map<String, Double> factors) implements RenewalForecastFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(RenewalForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
