package com.acme.finance.investor.capitalcall.forecast;

import java.util.Map;

public record CountryCapitalCallMetricAdjuster(Map<String, Double> factors) implements CapitalCallMetricModifier {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(CapitalCallMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
